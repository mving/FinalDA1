package ar.edu.dai.robotmonitor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import ar.edu.dai.robotmonitor.local.RobotEntity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class SyncState {
    object Initial : SyncState()
    object Loading : SyncState()
    object EmptyConfirmed : SyncState()
    object SuccessWithData : SyncState()
    object ErrorNoData : SyncState()
    object ErrorWithData : SyncState()
}

sealed class OperationStatus {
    object InProgress : OperationStatus()
    object Accepted : OperationStatus()
    data class Rejected(val reason: String) : OperationStatus()
    object UnknownError : OperationStatus()
}

data class UiState(
    val robots: List<RobotEntity> = emptyList(),
    val syncState: SyncState = SyncState.Initial,
    val search: String = "",
    val filterCritical: Boolean = false,
    val operatorMessage: String = "Sin consulta",
    val operatorLoading: Boolean = false,
    val operations: Map<String, OperationStatus> = emptyMap()
)

class RobotViewModel(private val repository: RobotRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    private var hasFetchedOnce = false

    init {
        viewModelScope.launch {
            repository.robotsFlow.collect { robots ->
                _uiState.update { state ->
                    val newSyncState = when (state.syncState) {
                        SyncState.Initial, SyncState.Loading -> if (robots.isNotEmpty()) SyncState.SuccessWithData else state.syncState
                        SyncState.ErrorNoData -> if (robots.isNotEmpty()) SyncState.ErrorWithData else SyncState.ErrorNoData
                        SyncState.ErrorWithData -> if (robots.isEmpty()) SyncState.ErrorNoData else SyncState.ErrorWithData
                        else -> state.syncState
                    }
                    state.copy(robots = robots, syncState = newSyncState)
                }
            }
        }
    }

    fun updateSearch(query: String) {
        _uiState.update { it.copy(search = query) }
    }

    fun toggleCriticalFilter() {
        _uiState.update { it.copy(filterCritical = !it.filterCritical) }
    }

    fun fetchOperator() {
        if (_uiState.value.operatorLoading) return
        _uiState.update { it.copy(operatorLoading = true, operatorMessage = "Consultando operador...") }
        viewModelScope.launch {
            try {
                val message = repository.getOperator()
                _uiState.update { it.copy(operatorLoading = false, operatorMessage = message) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(operatorLoading = false, operatorMessage = "No se pudo consultar el operador.") }
            }
        }
    }

    fun refresh() {
        _uiState.update { it.copy(syncState = SyncState.Loading) }
        viewModelScope.launch {
            try {
                val isEmpty = repository.fetchRobots()
                hasFetchedOnce = true
                _uiState.update { state ->
                    if (isEmpty) {
                        state.copy(syncState = SyncState.EmptyConfirmed)
                    } else {
                        state.copy(syncState = SyncState.SuccessWithData)
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { state ->
                    if (state.robots.isEmpty()) {
                        state.copy(syncState = SyncState.ErrorNoData)
                    } else {
                        state.copy(syncState = SyncState.ErrorWithData)
                    }
                }
            }
        }
    }

    fun requestOperation(id: String) {
        val state = _uiState.value
        val robot = state.robots.find { it.id == id }

        if (robot == null) return

        val currentOp = state.operations[id]
        if (currentOp is OperationStatus.InProgress) {
            return
        }

        // Validation
        if (robot.status != "IDLE") {
            _uiState.update { it.copy(operations = it.operations + (id to OperationStatus.Rejected("Robot no está IDLE"))) }
            return
        }
        if (robot.battery < 20) {
            _uiState.update { it.copy(operations = it.operations + (id to OperationStatus.Rejected("Batería insuficiente (<20%)"))) }
            return
        }
        val ageMs = System.currentTimeMillis() - robot.updatedAt
        if (ageMs > 30000L) {
            _uiState.update { it.copy(operations = it.operations + (id to OperationStatus.Rejected("Telemetría antigua (>30s)"))) }
            return
        }

        _uiState.update { it.copy(operations = it.operations + (id to OperationStatus.InProgress)) }

        viewModelScope.launch {
            try {
                val reply = repository.requestOperation(id)
                val newStatus = if (reply.accepted) {
                    OperationStatus.Accepted
                } else {
                    OperationStatus.Rejected(reply.detail.ifEmpty { "Solicitud rechazada" })
                }
                _uiState.update { it.copy(operations = it.operations + (id to newStatus)) }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update { it.copy(operations = it.operations + (id to OperationStatus.UnknownError)) }
            }
        }
    }

    class Factory(private val repository: RobotRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return RobotViewModel(repository) as T
        }
    }
}
