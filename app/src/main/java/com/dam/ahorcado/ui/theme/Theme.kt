package com.dam.ahorcado.ui.theme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
private val Light = lightColorScheme(primary=PurplePrimary)
private val Dark = darkColorScheme(primary=PurpleDark)
@Composable fun AhorcadoTheme(darkTheme:Boolean, content:@Composable ()->Unit) {
    MaterialTheme(colorScheme=if(darkTheme) Dark else Light, typography=AppTypography, shapes=AppShapes, content=content)
}
