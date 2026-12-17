package ar.edu.dai.robotmonitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import ar.edu.dai.robotmonitor.local.RobotDatabase
import ar.edu.dai.robotmonitor.local.RobotEntity
import ar.edu.dai.robotmonitor.mock.MockSettings
import ar.edu.dai.robotmonitor.remote.ApiClient

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val settings = MockSettings(applicationContext)
        val client = ApiClient(settings)
        val database = RobotDatabase.get(applicationContext)
        val repository = RobotRepository(client, database.robotDao())
        
        val viewModel: RobotViewModel by viewModels {
            RobotViewModel.Factory(repository)
        }

        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Color(0xFF174C72))) {
                RobotScreen(viewModel)
            }
        }
    }
}

@Composable
fun RobotScreen(viewModel: RobotViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val message = when (uiState.syncState) {
        SyncState.Initial -> "Sin información"
        SyncState.Loading -> "Actualizando..."
        SyncState.EmptyConfirmed -> "Flota vacía"
        SyncState.SuccessWithData -> "Consulta finalizada"
        SyncState.ErrorNoData -> "Sin robots (error de conexión)"
        SyncState.ErrorWithData -> "Error de conexión (mostrando datos cacheados)"
    }
    
    val loading = uiState.syncState == SyncState.Loading

    LaunchedEffect(Unit) {
        if (uiState.syncState == SyncState.Initial) {
            viewModel.refresh()
        }
    }

    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text("Robot Operations Monitor", style = MaterialTheme.typography.headlineSmall)
                Text("DAI · Proyecto base", style = MaterialTheme.typography.labelMedium)
            }
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text("Operador", style = MaterialTheme.typography.titleSmall)
                        OutlinedButton(onClick = { viewModel.fetchOperator() },
                            enabled = !uiState.operatorLoading) { Text("Consultar operador") }
                        if (uiState.operatorLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
                        Text(uiState.operatorMessage, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                OutlinedTextField(
                    value = uiState.search, 
                    onValueChange = { viewModel.updateSearch(it) },
                    label = { Text("Buscar por nombre o ID") }, 
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = uiState.filterCritical,
                        onCheckedChange = { viewModel.toggleCriticalFilter() }
                    )
                    Text("Mostrar solo estado crítico (ERROR o Batería < 20%)")
                }
            }
            item {
                Button(onClick = { viewModel.refresh() }, enabled = !loading,
                    modifier = Modifier.fillMaxWidth()) { Text("Actualizar") }
                if (loading) LinearProgressIndicator(Modifier.fillMaxWidth())
                Text(message, style = MaterialTheme.typography.bodyMedium)
            }
            
            val visible = uiState.robots.filter { 
                (it.name.contains(uiState.search, ignoreCase = true) || it.id.contains(uiState.search, ignoreCase = true)) &&
                (!uiState.filterCritical || it.status == "ERROR" || it.battery < 20)
            }
            
            item { Text("Robots: ${visible.size}", style = MaterialTheme.typography.titleMedium) }
            items(visible, key = { it.id }) { robot ->
                RobotCard(
                    robot = robot, 
                    opStatus = uiState.operations[robot.id],
                    onOperation = { viewModel.requestOperation(robot.id) }
                )
            }
        }
    }
}

@Composable
private fun RobotCard(robot: RobotEntity, opStatus: OperationStatus?, onOperation: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("${robot.id} · ${robot.name}", style = MaterialTheme.typography.titleMedium)
            Text("Sector: ${robot.sector}")
            Text("Batería: ${robot.battery}% · Estado: ${robot.status}")
            LinearProgressIndicator(progress = (robot.battery / 100f).coerceIn(0f, 1f),
                modifier = Modifier.fillMaxWidth())
            val seconds = ((System.currentTimeMillis() - robot.updatedAt) / 1000L).coerceAtLeast(0)
            Text("Antigüedad al renderizar: ${seconds}s", style = MaterialTheme.typography.bodySmall)
            
            val resultText = when(opStatus) {
                is OperationStatus.InProgress -> "Enviando solicitud..."
                is OperationStatus.Accepted -> "Operación completada"
                is OperationStatus.Rejected -> "Solicitud rechazada: ${opStatus.reason}"
                is OperationStatus.UnknownError -> "Error de comunicación"
                null -> ""
            }
            if (resultText.isNotEmpty()) {
                Text("Resultado: $resultText", style = MaterialTheme.typography.bodyMedium, color = if (opStatus is OperationStatus.Rejected || opStatus is OperationStatus.UnknownError) Color.Red else Color.Unspecified)
            }
            
            Button(
                onClick = onOperation, 
                enabled = opStatus !is OperationStatus.InProgress,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Solicitar operación")
            }
        }
    }
}
