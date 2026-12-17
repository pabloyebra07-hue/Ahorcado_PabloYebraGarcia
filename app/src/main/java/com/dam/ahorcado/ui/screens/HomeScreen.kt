package com.dam.ahorcado.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dam.ahorcado.R
import com.dam.ahorcado.data.model.Category
import com.dam.ahorcado.data.model.Difficulty
import com.dam.ahorcado.ui.theme.AhorcadoTheme
import com.dam.ahorcado.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(settings: SettingsViewModel, onStart:(String,Category,Difficulty)->Unit) {
    var player by rememberSaveable { mutableStateOf("") }
    var category by rememberSaveable { mutableStateOf(Category.ANIMALES) }
    var difficulty by rememberSaveable { mutableStateOf(Difficulty.NORMAL) }
    var expanded by remember { mutableStateOf(false) }
    var submitted by rememberSaveable { mutableStateOf(false) }
    val valid=player.isNotBlank()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment=Alignment.CenterHorizontally, verticalArrangement=Arrangement.spacedBy(14.dp)) {
        Text(stringResource(R.string.home_title), style=MaterialTheme.typography.headlineLarge)
        Text(stringResource(R.string.home_subtitle), style=MaterialTheme.typography.bodyLarge)
        OutlinedTextField(value=player,onValueChange={player=it;submitted=false},
            label={Text(stringResource(R.string.player_name))},singleLine=true,
            isError=submitted && !valid, modifier=Modifier.fillMaxWidth())
        if(submitted && !valid) Text(stringResource(R.string.name_error),color=MaterialTheme.colorScheme.error)
        Text(stringResource(R.string.category),style=MaterialTheme.typography.titleMedium)
        Category.entries.forEach { item ->
            Row(verticalAlignment=Alignment.CenterVertically, modifier=Modifier.fillMaxWidth()) {
                RadioButton(selected=category==item,onClick={category=item})
                Text(item.label)
            }
        }
        ExposedDropdownMenuBox(expanded=expanded,onExpandedChange={expanded=it}) {
            OutlinedTextField(value=difficulty.label,onValueChange={},readOnly=true,
                label={Text(stringResource(R.string.difficulty))},trailingIcon={ExposedDropdownMenuDefaults.TrailingIcon(expanded)},
                modifier=Modifier.menuAnchor().fillMaxWidth())
            ExposedDropdownMenu(expanded=expanded,onDismissRequest={expanded=false}) {
                Difficulty.entries.forEach { item -> DropdownMenuItem(text={Text(item.label)},onClick={difficulty=item;expanded=false}) }
            }
        }
        Button(onClick={ if(valid) onStart(player.trim(),category,difficulty) else submitted=true },
            modifier=Modifier.fillMaxWidth()) { Text(stringResource(R.string.start_game)) }
    }
}
@Preview(showBackground=true) @Composable private fun HomePreview(){ AhorcadoTheme(false){ HomeScreen(SettingsViewModel()) { _,_,_-> } } }
