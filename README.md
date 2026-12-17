*Ahorcado_PabloYebraGarcia*
=================================

Aplicación Android de **El Ahorcado**, desarrollada en Kotlin y Jetpack Compose (Material 3).

Juego en el que el jugador debe adivinar palabras letra a letra antes de quedarse sin intentos. La aplicación incluye diferentes categorías, niveles de dificultad, pistas y un sistema de puntuación.

*Pre-requisites*
---------------

* Experiencia básica con la sintaxis de Kotlin.
* Saber crear y ejecutar un proyecto en Android Studio.
* Conocer los conceptos básicos de Jetpack Compose.
* Tener instalado Android Studio.

*Getting Started*
-----------------

1. Descomprime el proyecto.
2. Abre la carpeta `Ahorcado_PabloYebraGarcia` desde Android Studio.
3. Espera a que termine la sincronización de Gradle.
4. Ejecuta la aplicación en un emulador o dispositivo Android (API 24 o superior).

*Funcionalidades*
-----------------

* **Inicio:** permite introducir el nombre del jugador, elegir una categoría (Animales, Informática y Deportes) y seleccionar la dificultad.
* **Juego:** muestra las letras probadas, los intentos restantes, el dibujo del ahorcado y la puntuación.
* **Pistas:** permite utilizar pistas durante la partida.
* **Abandono:** incluye una confirmación antes de abandonar una partida.
* **Resultado:** muestra la puntuación y la lista de palabras acertadas y no acertadas.
* **Compartir:** permite compartir los resultados mediante `Intent.ACTION_SEND`.
* **Ajustes:** permite seleccionar el tema claro u oscuro, jugar con 5 o 10 palabras, activar o desactivar las pistas y controlar la visibilidad de la categoría.

*Architecture*
--------------

* El estado de la partida se gestiona mediante `GameViewModel` y `StateFlow`.
* La información de la partida se conserva durante los cambios de configuración.
* La navegación está desarrollada con Compose, utilizando `Scaffold`, `NavigationBar` y `NavHost`.
* Los recursos están disponibles en español e inglés.

*Project Structure*
-------------------

El proyecto está organizado en los siguientes paquetes:

* `data/model`
* `data/words`
* `data`
* `viewmodel`
* `ui/navigation`
* `ui/screens`
* `ui/theme`

Las palabras están almacenadas en memoria mediante `Set<String>` por categoría. No se utiliza persistencia, por lo que los datos se reinician al cerrar la aplicación, tal como indica el enunciado.

*Development Notes*
-------------------

El proyecto toma como referencia de organización el ejercicio Unscramble del temario, separando el modelo y los datos de la lógica de estado gestionada mediante un ViewModel.

Las imágenes del ahorcado proceden del paquete de recursos facilitado para la práctica.