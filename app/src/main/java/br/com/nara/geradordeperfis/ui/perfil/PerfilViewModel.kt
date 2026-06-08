
package br.com.nara.geradordeperfis.ui.perfil

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PerfilViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        GerarPerfilUiState()
    )
    val uiState: StateFlow<GerarPerfilUiState> =
        _uiState.asStateFlow()
}
