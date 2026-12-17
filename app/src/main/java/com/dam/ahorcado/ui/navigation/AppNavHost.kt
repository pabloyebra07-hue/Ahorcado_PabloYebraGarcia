package com.dam.ahorcado.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.res.stringResource
import com.dam.ahorcado.R
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.dam.ahorcado.data.model.Category
import com.dam.ahorcado.data.model.Difficulty
import com.dam.ahorcado.ui.screens.*
import com.dam.ahorcado.viewmodel.GameViewModel
import com.dam.ahorcado.viewmodel.SettingsViewModel
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object Routes {
    const val HOME="home"; const val SETTINGS="settings"
    const val GAME="game/{player}/{category}/{difficulty}"
    const val RESULT="result/{player}/{score}"
    fun game(player:String, category:String, difficulty:String) =
        "game/${URLEncoder.encode(player, StandardCharsets.UTF_8.name())}/$category/$difficulty"
    fun result(player:String, score:Int) =
        "result/${URLEncoder.encode(player, StandardCharsets.UTF_8.name())}/$score"
}
@Composable
fun AhorcadoApp(settingsViewModel: SettingsViewModel) {
    val navController= rememberNavController()
    val gameViewModel: GameViewModel = viewModel()
    val backStack by navController.currentBackStackEntryAsState()
    val current=backStack?.destination?.route
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected=current==Routes.HOME || current?.startsWith("game") == true || current?.startsWith("result") == true,
                    onClick={navController.navigate(Routes.HOME){popUpTo(navController.graph.startDestinationId){saveState=true}; launchSingleTop=true; restoreState=true}},
                    icon={Icon(Icons.Default.Home, contentDescription=null)}, label={Text(stringResource(R.string.play_tab))})
                NavigationBarItem(selected=current==Routes.SETTINGS,
                    onClick={navController.navigate(Routes.SETTINGS){launchSingleTop=true}},
                    icon={Icon(Icons.Default.Settings, contentDescription=null)}, label={Text(stringResource(R.string.settings_tab))})
            }
        }
    ) { padding ->
        NavHost(navController=navController, startDestination=Routes.HOME, modifier=Modifier) {
            composable(Routes.HOME) {
                HomeScreen(settingsViewModel, onStart={player,cat,diff ->
                    gameViewModel.startGame(player,cat,diff,
                        settingsViewModel.uiState.value.wordsPerGame,
                        settingsViewModel.uiState.value.hintsEnabled,
                        settingsViewModel.uiState.value.showCategory)
                    navController.navigate(Routes.game(player,cat.name,diff.name))
                })
            }
            composable(Routes.GAME, arguments=listOf(
                navArgument("player"){type=NavType.StringType},
                navArgument("category"){type=NavType.StringType},
                navArgument("difficulty"){type=NavType.StringType}
            )) { entry ->
                GameScreen(gameViewModel, settingsViewModel, onFinish={player,score ->
                    navController.navigate(Routes.result(player,score)) { popUpTo(Routes.HOME) }
                }, onAbandon={ navController.popBackStack(Routes.HOME,false) })
            }
            composable(Routes.RESULT, arguments=listOf(
                navArgument("player"){type=NavType.StringType},
                navArgument("score"){type=NavType.IntType}
            )) { entry ->
                val player=URLDecoder.decode(entry.arguments?.getString("player").orEmpty(), StandardCharsets.UTF_8.name())
                val score=entry.arguments?.getInt("score") ?: 0
                ResultScreen(player,score,gameViewModel,onPlayAgain={ gameViewModel.reset(); navController.navigate(Routes.HOME){popUpTo(0)} })
            }
            composable(Routes.SETTINGS) { SettingsScreen(settingsViewModel) }
        }
    }
}
