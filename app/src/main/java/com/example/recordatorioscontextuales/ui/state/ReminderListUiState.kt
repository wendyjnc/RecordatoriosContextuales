package com.example.recordatorioscontextuales.ui.state

import com.example.recordatorioscontextuales.Recordatorio

sealed interface ReminderListUiState {
    //La aplicación está obteniendo los recordatorios
    data object Cargando : ReminderListUiState

    //No existen recordatorios
    data object Vacio : ReminderListUiState

    //Existen recordatorios para mostrar
    data class ConDatos(
        val recordatorios: List<Recordatorio>
    ) : ReminderListUiState

    //Ocurrió un error al obtener los recordatorios
    data class Error (
        val mensaje: String
    ) : ReminderListUiState
}