package ar.edu.dai.robotmonitor

import ar.edu.dai.robotmonitor.local.RobotDao
import ar.edu.dai.robotmonitor.local.RobotEntity
import ar.edu.dai.robotmonitor.mock.OperatorSource
import ar.edu.dai.robotmonitor.remote.ApiClient
import kotlinx.coroutines.flow.Flow

class RobotRepository(
    private val client: ApiClient,
    private val dao: RobotDao
) {
    val robotsFlow: Flow<List<RobotEntity>> = dao.observarTodos()

    suspend fun fetchRobots(): Boolean {
        val dtos = client.api.obtenerRobots()
        val entities = dtos.map {
            RobotEntity(
                id = it.id,
                name = it.name,
                sector = it.sector,
                battery = it.battery,
                status = it.status,
                updatedAt = it.updatedAt
            )
        }
        dao.reemplazarTodos(entities)
        return entities.isEmpty()
    }

    suspend fun getOperator(): String {
        val publico = client.operatorSource() == OperatorSource.PUBLIC
        val origen = if (publico) "HTTPS público" else "Mock local"
        val api = if (publico) client.publicOperator else client.mockOperator
        val ficha = api.consultarOperador()
        return "$origen: ${ficha.name} (${ficha.username})"
    }

    suspend fun requestOperation(id: String) = client.api.solicitarOperacion(id)
}