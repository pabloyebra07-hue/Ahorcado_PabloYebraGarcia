package com.dam.ahorcado.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dam.ahorcado.R
import com.dam.ahorcado.ui.theme.AhorcadoTheme
import com.dam.ahorcado.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(viewModel:SettingsViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize().padding(24.dp),verticalArrangement=Arrangement.spacedBy(20.dp)) {
        Text(stringResource(R.string.settings_title),style=MaterialTheme.typography.headlineLarge)
        SettingSwitch(stringResource(R.string.dark_theme),state.darkTheme,viewModel::setDarkTheme)
        SettingSwitch(stringResource(R.string.hints),state.hintsEnabled,viewModel::setHints)
        Row(verticalAlignment=Alignment.CenterVertically) {
            Checkbox(checked=state.showCategory,onCheckedChange=viewModel::setShowCategory)
            Text(stringResource(R.string.show_category))
        }
        Text(stringResource(R.string.words_per_game,state.wordsPerGame),style=MaterialTheme.typography.titleMedium)
        Row(verticalAlignment=Alignment.CenterVertically) {
            RadioButton(selected=state.wordsPerGame==5,onClick={viewModel.setWords(5)})
            Text("5")
            Spacer(Modifier.width(24.dp))
            RadioButton(selected=state.wordsPerGame==10,onClick={viewModel.setWords(10)})
            Text("10")
        }
        Text(stringResource(R.string.settings_note),style=MaterialTheme.typography.bodySmall)
    }
}
@Composable private fun SettingSwitch(label:String,checked:Boolean,onChange:(Boolean)->Unit) {
    Row(Modifier.fillMaxWidth(),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.SpaceBetween) {
        Text(label); Switch(checked=checked,onCheckedChange=onChange)
    }
}
@Preview(showBackground=true) @Composable private fun SettingsPreview(){ AhorcadoTheme(false){ SettingsScreen(SettingsViewModel()) } }
