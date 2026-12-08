package com.example.recordatorioscontextuales.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.recordatorioscontextuales.Categoria
import com.example.recordatorioscontextuales.Prioridad
import com.example.recordatorioscontextuales.components.CampoDescripcion
import com.example.recordatorioscontextuales.components.CampoTitulo
import com.example.recordatorioscontextuales.components.SelectorCategoria
import com.example.recordatorioscontextuales.components.SelectorPrioridad
import com.example.recordatorioscontextuales.ui.state.ReminderFormUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReminderFormScreen(
    uiState: ReminderFormUiState,
    onTituloChange: (String) -> Unit,
    onDescripcionChange: (String) -> Unit,
    onCategoriaChange: (Categoria) -> Unit,
    onPrioridadChange: (Prioridad) -> Unit,
    onGuardar: () -> Unit,
    onCancelar: () -> Unit,
    /*titulo: String,
    descripcion: String,
    categoria: Categoria?,
    prioridad: Prioridad?,
    puedeGuardar: Boolean = true,
    guardando: Boolean = false*/
){
    //Validaciones
    /*val tituloValido = titulo.trim().length>=4
    val descripcionValida = descripcion.length <= 200
    val categoriaValida =
        categoria != null && Categoria.opciones.contains(categoria)
    val prioridadValida =
        prioridad != null && Prioridad.opciones.contains(prioridad)

    val formularioValido =
        tituloValido &&
                descripcionValida &&
                categoriaValida &&
                prioridadValida &&
                puedeGuardar

    //Mensajes de error

    val errorTitulo = when{
        titulo.isBlank() -> "El título es obligatorio."
        !tituloValido -> "El título debe tener al menos 4 caracteres."
        else -> null
    }
    val errorDescripcion =
        if (!descripcionValida){
            "La descripción no puede superar los 200 caracteres."
        }else {
            null
        }
    val errorCategoria =
        if (!categoriaValida) "Seleccioná una categoria." else null
    val errorPrioridad =
        if (!prioridadValida) "Seleccioná una prioridad." else null

    */

    //var mostrarCategorias by remember { mutableStateOf(false) }
    //var mostrarPrioridades by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title= { Text("Nuevo recordatorio") },
                navigationIcon = {
                    TextButton(
                        onClick = onCancelar,
                        enabled = !uiState.enviando
                    ) {
                        Text("Volver")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CampoTitulo(
                value = uiState.titulo,
                onValueChange = onTituloChange,
                errorMessage = uiState.errorTitulo
            )
            CampoDescripcion(
                value = uiState.descripcion,
                onValueChange = onDescripcionChange,
                    /*{nuevoTexto->
                    if (nuevoTexto.length<=200){
                        onDescripcionChange(nuevoTexto)
                    }
                },*/
                errorMessage = uiState.errorDescripcion
            )
            SelectorCategoria(
                categoria = uiState.categoria,
                onCategoriaChange = onCategoriaChange,
                errorMessage = uiState.errorCategoria
            )
            SelectorPrioridad(
                prioridad = uiState.prioridad,
                onPrioridadChange = onPrioridadChange,
                errorMessage = uiState.errorPrioridad
            )

            if(uiState.errorGeneral !=null){
                Text(
                    text = uiState.errorGeneral,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextButton(
                    onClick = onCancelar,
                    modifier = Modifier.weight(1f),
                    enabled = !uiState.enviando //!guardando
                ) {
                    Text("Cancelar")
                }
                Button(
                    onClick = onGuardar,
                    modifier = Modifier.weight(1f),
                    enabled = !uiState.enviando //formularioValido && !guardando
                ) {
                    Text(
                        if (uiState.enviando) "Guardando..."
                        else "Guardar"
                    )
                }
            }
            if(uiState.enviando){
                CircularProgressIndicator()
            }
            /*

            OutlinedTextField(
                value = titulo,
                onValueChange = onTituloChange,
                label = {Text("Titulo")},
                placeholder = {Text("Ej. Entregar informe")},
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = descripcion,
                onValueChange = onDescripcionChange,
                label = {Text("Descripción")},
                placeholder = {Text("Describí el recordatorio")},
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )
            //Selector de categoria
            Column {
                Text("Categoria")

                Box(
                    modifier = Modifier.wrapContentSize()
                ){
                    TextButton(
                        onClick = {mostrarCategorias=true}
                    ) {
                        Text(categoria?.etiqueta ?: "Seleccionar categoria")
                    }

                    DropdownMenu(
                        expanded = mostrarCategorias,
                        onDismissRequest = {
                            mostrarCategorias=false
                        }
                    ) {
                        Categoria.opciones.forEach { opcion ->
                            DropdownMenuItem(
                                text = {
                                    Text(opcion.etiqueta)
                                },
                                onClick = {
                                    onCategoriaChange(opcion)
                                    mostrarCategorias=false
                                }
                            )
                        }
                    }
                }
            }
            //Selector de prioridad
            Column {
                Text("Prioridad")

                TextButton(
                    onClick = {mostrarPrioridades=true}
                ) {
                    Text(prioridad?.etiqueta ?: "Seleccionar prioridad")
                }

                DropdownMenu(
                    expanded = mostrarPrioridades,
                    onDismissRequest = {
                        mostrarPrioridades=false
                    }
                ) {
                    Prioridad.opciones.forEach { opcion ->
                        DropdownMenuItem(
                            text = {
                                Text(opcion.etiqueta)
                            },
                            onClick = {
                                onPrioridadChange(opcion)
                                mostrarPrioridades=false
                            }
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    TextButton(
                        onClick = onCancelar,
                        modifier = Modifier.weight(1f),
                        enabled = !guardando
                    ) {
                        Text("Cancelar")
                    }

                    Button(
                        onClick = onGuardar,
                        modifier = Modifier.weight(1f),
                        enabled = puedeGuardar && !guardando
                    ) {
                        Text(
                            if (guardando) "Guardando..."
                            else "Guardar"
                        )
                    }
                }
            }*/
        }
    }
}