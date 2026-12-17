package com.dam.ahorcado.viewmodel
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SettingsUiState(val darkTheme:Boolean=false, val wordsPerGame:Int=5, val hintsEnabled:Boolean=true, val showCategory:Boolean=true)
class SettingsViewModel: ViewModel() {
    private val _uiState= MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()
    fun setDarkTheme(value:Boolean) = _uiState.update { it.copy(darkTheme=value) }
    fun setWords(value:Int) = _uiState.update { it.copy(wordsPerGame=if(value<8) 5 else 10) }
    fun setHints(value:Boolean) = _uiState.update { it.copy(hintsEnabled=value) }
    fun setShowCategory(value:Boolean) = _uiState.update { it.copy(showCategory=value) }
}
