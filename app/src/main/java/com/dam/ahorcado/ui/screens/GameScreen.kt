package com.dam.ahorcado.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dam.ahorcado.R
import com.dam.ahorcado.ui.theme.AhorcadoTheme
import com.dam.ahorcado.viewmodel.GameViewModel
import com.dam.ahorcado.viewmodel.SettingsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(viewModel:GameViewModel, settingsViewModel:SettingsViewModel, onFinish:(String,Int)->Unit,onAbandon:()->Unit) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val settings by settingsViewModel.uiState.collectAsStateWithLifecycle()
    LaunchedEffect(settings.wordsPerGame, settings.hintsEnabled, settings.showCategory) {
        viewModel.updateSettings(settings.wordsPerGame, settings.hintsEnabled, settings.showCategory)
    }
    var letter by rememberSaveable { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    LaunchedEffect(state.isGameOver) { if(state.isGameOver) onFinish(state.player,state.score) }
    Scaffold(topBar={ TopAppBar(title={Text(stringResource(R.string.game_title))},
        navigationIcon={}, actions={TextButton(onClick={showDialog=true}){Text(stringResource(R.string.abandon))}}) }) { inner ->
        Column(Modifier.fillMaxSize().padding(inner).verticalScroll(rememberScrollState()).padding(18.dp),
            horizontalAlignment=Alignment.CenterHorizontally, verticalArrangement=Arrangement.spacedBy(10.dp)) {
            Text("${state.player} · ${state.wordNumber}/${state.wordsPerGame}",style=MaterialTheme.typography.titleMedium)
            if(state.showCategory) Text(state.category.lowercase().replaceFirstChar { it.uppercase() })
            ImageHangman(state.wrongAttempts)
            Text(state.hiddenWord,style=MaterialTheme.typography.headlineLarge)
            Text(stringResource(R.string.attempts,state.remainingAttempts,state.maxAttempts))
            LinearProgressIndicator(progress={state.remainingAttempts.toFloat()/state.maxAttempts}, modifier=Modifier.fillMaxWidth())
            OutlinedTextField(value=letter,onValueChange={letter=it.take(1).uppercase()},
                label={Text(stringResource(R.string.enter_letter))},singleLine=true,
                isError=state.lastGuessWasRepeated, modifier=Modifier.fillMaxWidth())
            if(state.lastGuessWasRepeated) Text(stringResource(R.string.repeated_letter),color=MaterialTheme.colorScheme.error)
            Button(onClick={viewModel.guessLetter(letter);letter=""},modifier=Modifier.fillMaxWidth()) { Text(stringResource(R.string.try_letter)) }
            Text("${stringResource(R.string.used_letters)} ${state.guessedLetters.sorted().joinToString(" · ")}")
            if(state.hintsEnabled) OutlinedButton(onClick = { viewModel.useHint() }) {
                Text(stringResource(id = R.string.hint))
            }
            Text("${stringResource(R.string.score)}: ${state.score}")
        }
    }
    if(showDialog) AlertDialog(onDismissRequest={showDialog=false},
        title={Text(stringResource(R.string.abandon_title))},text={Text(stringResource(R.string.abandon_message))},
        confirmButton={TextButton(onClick={showDialog=false;onAbandon()}){Text(stringResource(R.string.yes))}},
        dismissButton={TextButton(onClick={showDialog=false}){Text(stringResource(R.string.no))}})
}
@Composable private fun ImageHangman(failures:Int) {
    val images=listOf(R.drawable.ahorcado1,R.drawable.ahorcado2,R.drawable.ahorcado3,R.drawable.ahorcado4,R.drawable.ahorcado5,R.drawable.ahorcado6,R.drawable.ahorcado7)
    androidx.compose.foundation.Image(painter=painterResource(images[failures.coerceIn(0,6)]),
        contentDescription=stringResource(R.string.hangman_image),modifier=Modifier.size(330.dp))
}
@Preview(showBackground=true) @Composable private fun GamePreview(){ AhorcadoTheme(false){ Text("Vista previa del juego") } }
