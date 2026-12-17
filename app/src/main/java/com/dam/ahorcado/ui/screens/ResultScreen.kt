package com.dam.ahorcado.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import com.dam.ahorcado.R
import com.dam.ahorcado.ui.theme.AhorcadoTheme
import com.dam.ahorcado.viewmodel.GameViewModel

@Composable
fun ResultScreen(player:String,score:Int,viewModel:GameViewModel,onPlayAgain:()->Unit) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context= LocalContext.current
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        Text(stringResource(R.string.result_title),style=MaterialTheme.typography.headlineLarge)
        Text(stringResource(R.string.final_score,player,score),style=MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))
        Text(stringResource(R.string.words_played),style=MaterialTheme.typography.titleMedium)
        LazyColumn(Modifier.weight(1f)) {
            items(state.playedWords) { item ->
                Card(Modifier.fillMaxWidth().padding(vertical=4.dp)) {
                    Row(Modifier.padding(14.dp),horizontalArrangement=Arrangement.SpaceBetween) {
                        Text(item.word)
                        Text(if(item.guessed) stringResource(R.string.correct) else stringResource(R.string.not_guessed),
                            color=if(item.guessed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
        Button(onClick={
            val text=context.getString(R.string.share_text,player,score)
            val send=Intent(Intent.ACTION_SEND).apply { type="text/plain"; putExtra(Intent.EXTRA_TEXT,text) }
            context.startActivity(Intent.createChooser(send,context.getString(R.string.share_result)))
        },modifier=Modifier.fillMaxWidth()) { Text(stringResource(R.string.share_result)) }
        OutlinedButton(onClick=onPlayAgain,modifier=Modifier.fillMaxWidth()) { Text(stringResource(R.string.play_again)) }
    }
}
@Preview(showBackground=true) @Composable private fun ResultPreview(){ AhorcadoTheme(false){ Text("Resultado") } }
