# Práctica Tema 2 – Brian Cortés (PMDM)

App Android en Kotlin que amplía mi práctica del tema 1 (intents). Mantiene la llamada, la web, la alarma y compartir, y añade una configuración con controles de entrada, un juego de dados y chistes con voz. Las esperas se hacen con **corrutinas**.

## Pantallas

| Activity | Qué hace |
|---|---|
| `ConfigActivity` | Primera pantalla. Pide los datos y, tras un ProgressBar, pasa al principal. |
| `MainActivity` | Imagen grande, saludo con la edad y 6 botones con icono: Llamada, Web, Alarma, Compartir, Dados y Chistes. Engranaje para volver a la configuración. |
| `CallActivity` / `UrlActivity` | Las del tema 1 (llamada con permiso y abrir una web). |
| `DadosActivity` | Juego de dados basado en el repositorio *Aplicacion-dados-en-kotlin*. |
| `ChistesActivity` | 10 chistes con voz basados en el repositorio *Sintetizar-en-voz-un-texto*. |

<!-- Capturas: ![Configuración](capturas/config.png) ![Principal](capturas/principal.png) ![Dados](capturas/dados.png) ![Chistes](capturas/chistes.png) -->

## Configuración: qué hace cada control

| Componente | Para qué se usa |
|---|---|
| EditText nombre | Saludo del principal y bienvenida por voz en los chistes. |
| EditText teléfono | Número al que llama la pantalla de llamada (tema 1). |
| DatePicker (DatePickerDialog) | Fecha de nacimiento. El principal calcula la edad. |
| Spinner + ArrayAdapter | Tiempo entre tiradas de los dados (1, 2 o 3 segundos). |
| RadioButton (RadioGroup) | Número de dados con los que se juega (1, 2 o 3). |
| CheckBox "Mostrar carta" | Al terminar la tirada sale una carta según lo buena que haya sido. |
| CheckBox "Voz lenta" | Velocidad de la voz de los chistes (0.7 o 1.0). |

Los datos se pasan al principal con `putExtra` y el principal se los pasa a Dados y a Chistes.

## ProgressBar con corrutinas

`CoroutineScope(Dispatchers.Main)` como atributo, `launch` para iniciar y `delay` para esperar sin bloquear el hilo principal. El scope se cancela en `onDestroy()`.

- **Configuración**: barra horizontal de 0 a 100 % antes de entrar al principal.
- **Chistes**: ProgressBar circular mientras se prepara el TextToSpeech.

## Cambios sobre el repositorio de los dados

- Executors cambiados por una corrutina (`repeat(5)` + `delay(segundos * 1000)`).
- Se juega con 1, 2 o 3 dados según la configuración; los que sobran se ocultan.
- Corregido: `Random.nextInt(1, 6)` nunca saca un 6, ahora es `(1..6).random()`; y el `for (i in 0..3)` se salía del array.
- Carta según el porcentaje de la suma sobre el máximo posible (≥80 %, ≥50 % o menos).

## Cambios sobre el repositorio de la voz

- 10 chistes en un `object Chistes`.
- Se mantiene la doble pulsación: 1 toque explica el botón y 2 toques cuentan un chiste.
- Chiste aleatorio de la lista.
- Bienvenida por voz con el nombre.
- Thread + Handler cambiados por una corrutina.

## Dependencia añadida

```toml
kotlinx-coroutines-android = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "coroutines" }
```
