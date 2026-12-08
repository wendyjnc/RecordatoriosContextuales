package com.example.recordatorioscontextuales


import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recordatorioscontextuales.ViewModel.ReminderFormViewModel
import com.example.recordatorioscontextuales.ViewModel.ReminderListViewModel
import com.example.recordatorioscontextuales.screens.ReminderDetailScreen
import com.example.recordatorioscontextuales.screens.ReminderFormScreen
import com.example.recordatorioscontextuales.screens.ReminderListScreen
import com.example.recordatorioscontextuales.ui.state.ReminderListUiState

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    val listViewModel : ReminderListViewModel = viewModel()
    val listUiState = listViewModel.uiState.collectAsStateWithLifecycle()

    //Lista observable de recordatorios
    /*val recordatorios = remember {
        mutableStateListOf<Recordatorio>().apply {
            addAll(ReminderData.recordatorios)
        }
    }*/

    NavHost(
        navController= navController,
        startDestination = "listado"
    ){
        //Pantalla de listado
        composable("listado"){
            ReminderListScreen(
                //recordatorios = recordatorios,
                uiState = listUiState.value,
                onCreateClick = {
                    navController.navigate("crear")
                },
                onReminderClick = { id ->
                    navController.navigate("detalle/$id")
                },
                onRetry = {
                    listViewModel.reintentar()
                },
                onSimularVacio = {
                    listViewModel.simularEstadoVacio()
                },
                onSimularError = {
                    listViewModel.simularEstadoError()
                },
                onRestaurarDatos = {
                    listViewModel.restaurarDatos()
                }
            )
        }
        //Pantalla de creacion
        composable ("crear"){
            /*var titulo by remember { mutableStateOf("") }
            var descripcion by remember { mutableStateOf("") }
            var categoria by remember { mutableStateOf<Categoria?>(null) }
            var prioridad by remember { mutableStateOf<Prioridad?>(null) }*/

            val formViewModel : ReminderFormViewModel = viewModel()
            val formUiState =
                formViewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(formUiState.value.guardadoExitosamente) {
                if (formUiState.value.guardadoExitosamente){
                    listViewModel.cargarRecordatorios()
                    navController.popBackStack()
                }
            }

            ReminderFormScreen(
                /*titulo = titulo,
                descripcion = descripcion,
                categoria = categoria,
                prioridad = prioridad,*/
                uiState = formUiState.value,

                onTituloChange = {valor ->
                    formViewModel.onTituloChange(valor)
                },//titulo = it
                onDescripcionChange = {valor ->
                    formViewModel.onDescipcionChange(valor)
                },//descripcion = it
                onCategoriaChange = {categoria ->
                    formViewModel.onCategoriaChante(categoria)
                },
                onPrioridadChange = {prioridad ->
                    formViewModel.onPrioridadChange(prioridad)
                },

                onGuardar = {
                    formViewModel.guardarRecordatorio()

                    /*val tituloLimpio = titulo.trim()

                    val tituloValido = tituloLimpio.length >= 4
                    val descripcionValida = descripcion.length <= 200
                    val categoriaValida =
                        categoria != null && Categoria.opciones.contains(categoria)
                    val prioridadValida =
                        prioridad != null && Prioridad.opciones.contains(prioridad)

                    if (
                        tituloValido &&
                        descripcionValida &&
                        categoriaValida &&
                        prioridadValida
                    ){
                        val nuevoRecordatorio = Recordatorio(
                            id = (recordatorios.maxOfOrNull { it.id } ?: 0) +1,
                            titulo = tituloLimpio,
                            descripcion = descripcion.trim(),
                            categoria = categoria!!,
                            prioridad = prioridad!!,
                            estado = EstadoRecordatorio.Pendiente
                        )
                        recordatorios.add(nuevoRecordatorio)
                        navController.popBackStack()
                    }*/
                    /*
                    if(
                        titulo.isNotBlank() &&
                        categoria != null &&
                        prioridad != null
                    ){
                        val nuevoRecordatorio = Recordatorio(
                            id = (recordatorios.maxOfOrNull { it.id }?: 0)+1,
                            titulo = titulo.trim(),
                            descripcion = descripcion.trim(),
                            categoria = categoria!!,
                            prioridad = prioridad!!,
                            estado = EstadoRecordatorio.Pendiente
                        )

                        recordatorios.add(nuevoRecordatorio)
                        navController.popBackStack()
                    }*/
                },
                onCancelar = {
                    navController.popBackStack()
                }/*,

                puedeGuardar = titulo.isNotBlank() &&
                    categoria != null &&
                    prioridad != null*/
            )
        }

        //Pantalla de detalle
        composable (
            route = "detalle/{id}",
            arguments = listOf(
                navArgument("id"){
                    type = NavType.IntType
                }
            )
        ){ backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1

            val recordatorios = when (val estado = listUiState.value){
                is ReminderListUiState.ConDatos -> estado.recordatorios
                else -> emptyList()
            }

            val recordatorio = recordatorios.firstOrNull{
                it.id == id
            }

            if (recordatorio != null){
                ReminderDetailScreen(
                    recordatorio = recordatorio,
                    onVolver = {
                        navController.popBackStack()
                    }
                )
            } else {
                Text("No se encontró el recordatorio.")
            }
        }
    }
}