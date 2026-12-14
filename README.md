# Gaincore

Aplicación Android para registrar entrenamientos de fuerza: crea rutinas, anota series, repeticiones y cargas durante la sesión y consulta tu progreso.

Proyecto de la asignatura **Programación Multimedia y Dispositivos Móviles (PMDM)** · Ciclo Formativo de Grado Superior en Desarrollo de Aplicaciones Multiplataforma (2.º curso) · Autor: **Aarón Delgado Martín**.

Este documento es la memoria de la **Actividad 1: anatomía de un proyecto, archivos base y arquitectura en `src`**.

## Índice

1. [Resumen](#1-resumen)
2. [Estudio de mercado](#2-estudio-de-mercado)
3. [Contenido multimedia](#3-contenido-multimedia)
4. [Stack tecnológico y justificación](#4-stack-tecnológico-y-justificación)
5. [Instalación y ejecución](#5-instalación-y-ejecución)
6. [Estructura del proyecto](#6-estructura-del-proyecto)
7. [Archivos de la raíz](#7-archivos-de-la-raíz)
8. [Módulo `app` y carpetas de `src`](#8-módulo-app-y-carpetas-de-src)
9. [Arquitectura de `src` y justificación](#9-arquitectura-de-src-y-justificación)
10. [Calidad del código](#10-calidad-del-código)
11. [Funcionalidad actual](#11-funcionalidad-actual)
12. [Control de versiones](#12-control-de-versiones)
13. [Revisión crítica del esqueleto generado con IA](#13-revisión-crítica-del-esqueleto-generado-con-ia)
14. [Registro del uso de la IA](#14-registro-del-uso-de-la-ia)
15. [Limitaciones y trabajo futuro](#15-limitaciones-y-trabajo-futuro)
16. [Referencias](#16-referencias)

---

## 1. Resumen

Quienes entrenan con pesas suelen apuntar sus series, repeticiones y cargas en las notas del móvil o en hojas de cálculo, lo que dificulta consultar su evolución y repetir rutinas. Gaincore es una aplicación móvil para Android que pretende resolver esa necesidad.

**Problema que resuelve:** registrar entrenamientos con pocos toques y ver la evolución sin organizar los datos a mano.

**Público objetivo:** personas que entrenan con pesas en el gimnasio, desde principiantes hasta usuarios con experiencia que quieren una herramienta sencilla.

**Objetivo principal:** ofrecer una herramienta simple para crear rutinas, registrar cada entrenamiento durante la sesión y consultar el progreso mediante gráficas y estadísticas.

**Alcance:** producto mínimo viable centrado en el registro de entrenamientos. Quedan fuera la nutrición, la inteligencia artificial y las funciones sociales avanzadas.

**Metodología de diseño:** Doble Diamante (fases de descubrir y definir), pautas de Material Design 3 y heurísticas de usabilidad de Nielsen.

**Palabras clave:** Android, ejercicio, gimnasio, progreso, rutinas.

## 2. Estudio de mercado

El sector de las aplicaciones de fitness crece de forma sostenida: Grand View Research (2026) estima su tamaño en 12 100 millones de dólares en 2025 y prevé 33 600 millones en 2033, con un crecimiento anual compuesto del 13,4 %. La literatura científica también respalda el uso de aplicaciones móviles para aumentar la actividad física y señala que ofrecer retroalimentación sobre el progreso, acceso al historial y facilidad de uso favorece la constancia. Esos tres factores son el núcleo de la propuesta de Gaincore.

### Competidores directos

| Aplicación | Qué ofrece | Diferencia con Gaincore |
|---|---|---|
| **Hevy** | Registro de entrenamientos, rutinas, estadísticas, comunidad y versión para Wear OS. Gratuita con suscripción opcional. | Gaincore no incluye comunidad ni funciones sociales en su primera versión. |
| **Strong** | Registrador conocido por su interfaz sencilla, pensado para rutinas de fuerza. Versión gratuita y de pago (PRO). | Comparte la filosofía de sencillez, pero se desarrolla de forma nativa para Android con Material Design. |
| **JEFIT** | Planificador con miles de planes, vídeos de ejercicios y seguimiento. Gratuita con compras dentro de la app. | Su cantidad de opciones puede abrumar a un principiante; Gaincore ofrece pocas pantallas y acciones. |
| **Fitbod** | Entrenamientos personalizados con inteligencia artificial y biblioteca de más de mil ejercicios con vídeo. Suscripción. | Gaincore descarta la IA en esta fase y deja el control de las rutinas al usuario. |

### Competidores indirectos

| Aplicación | Qué ofrece | Diferencia con Gaincore |
|---|---|---|
| **Strava** | Registro de actividades al aire libre con componente de red social. | Está orientada a deporte con GPS; Gaincore se centra en la fuerza en el gimnasio. |
| **MyFitnessPal** | Seguimiento de calorías y nutrientes, con registro de ejercicio. | Su foco es la alimentación, que queda fuera del alcance de Gaincore. |
| **Notas o hojas de cálculo** | Solución improvisada, gratuita y flexible. | No ofrece rutinas reutilizables, temporizadores ni gráficas; Gaincore las automatiza. |

### Conclusión

Hay aplicaciones muy completas, pero con uso extendido de suscripciones, funciones avanzadas o IA que no todos necesitan. Queda espacio para una aplicación ligera que haga bien una sola tarea: registrar entrenamientos con rapidez y mostrar la evolución del usuario.

## 3. Contenido multimedia

La aplicación gestionará:

- **Imágenes de ejercicios:** miniaturas en el listado de ejercicios y rutinas.
- **Vídeos demostrativos:** clips cortos que enseñan la técnica de cada ejercicio.

La incorporación real de este contenido y su reproducción se aborda en las Actividades 2 y 3. En la Actividad 1 se deja la base del proyecto preparada.

## 4. Stack tecnológico y justificación

| Elemento | Elección | Motivo |
|---|---|---|
| Lenguaje | **Kotlin** | Lenguaje oficial para Android. |
| Interfaz | **Jetpack Compose + Material 3** | Interfaz declarativa con poco código; aplica directamente las pautas de Material Design definidas en el diseño. |
| Compilación | **Gradle (Kotlin DSL)** con catálogo de versiones (`libs.versions.toml`) | Estándar de Android; el catálogo centraliza las versiones. |
| Navegación | **Navigation Compose** | Biblioteca oficial para navegar entre pantallas en Compose. |
| SDK | `minSdk 26` (Android 8.0) | Cubre prácticamente todos los móviles actuales. |
| Calidad | **Spotless + ktlint** y **Android Lint** | Formateo y linter del código Kotlin, y análisis específico de Android. |
| Control de versiones | **Git + GitHub** | Historial de commits progresivos. |
| Publicación prevista (Actividad 4) | **APK firmado** | Archivo instalable directamente. La publicación en Google Play se valorará después. |

**¿Por qué nativo y no multiplataforma?** Gaincore es una app solo para Android; un desarrollo nativo da acceso directo a audio, vídeo y almacenamiento, y evita capas intermedias.

## 5. Instalación y ejecución

### Requisitos

- [Android Studio](https://developer.android.com/studio) (versión estable reciente). Incluye el JDK y el SDK de Android necesarios.
- [Git](https://git-scm.com/).
- Un emulador de Android (se crea en Android Studio) o un móvil Android con depuración USB.
- **Importante:** la ruta donde clones el proyecto **no debe contener tildes ni caracteres no ASCII** (por ejemplo, `C:\dev\Gaincore`). El plugin de Android de Gradle falla en caso contrario.

### Pasos

1. Clona el repositorio:
   ```bash
   git clone https://github.com/aarondm7/Gaincore.git
   ```
2. Crea tu archivo de variables de entorno a partir de la plantilla:
    - Windows (PowerShell): `Copy-Item .env.example .env.local`
    - macOS / Linux: `cp .env.example .env.local`
3. Abre Android Studio, elige **Open** y selecciona la carpeta `Gaincore`.
4. Espera a que termine la sincronización de Gradle (la primera vez descarga dependencias).
5. Crea un emulador en **Tools → Device Manager → Create Device** (por ejemplo, un Pixel con una imagen de sistema reciente) o conecta un móvil.
6. Pulsa **Run** (▶) con el módulo `app` seleccionado.

### Desde la terminal

En Windows usa `.\gradlew.bat` y en macOS / Linux `./gradlew`.

| Comando | Qué hace |
|---|---|
| `./gradlew assembleDebug` | Compila la app en modo debug. |
| `./gradlew spotlessCheck` | Comprueba el formato del código. |
| `./gradlew spotlessApply` | Corrige el formato automáticamente. |
| `./gradlew lint` | Ejecuta el análisis de Android Lint. |
| `./gradlew test` | Ejecuta las pruebas unitarias. |
| `./gradlew :app:dependencies --write-locks` | Regenera `gradle.lockfile` tras cambiar dependencias. |

**Si tu perfil de usuario contiene tildes u otros caracteres no ASCII**, Gradle puede fallar al ejecutar las pruebas. En PowerShell, indica una carpeta de caché sin caracteres especiales antes de lanzarlas:

```powershell
$env:GRADLE_USER_HOME = "C:\dev\.gradle-home"
./gradlew test
```

Esto solo afecta a esa sesión de terminal. La primera vez vuelve a descargar las dependencias.

## 6. Estructura del proyecto

```
Gaincore/
├── .editorconfig               reglas de estilo para ktlint
├── .env.example                plantilla de variables de entorno (sí a Git)
├── .env.local                  valores reales (NO a Git, ignorado)
├── .gitignore
├── README.md
├── build.gradle.kts            configuración común de Gradle
├── settings.gradle.kts         nombre del proyecto y módulos
├── settings-gradle.lockfile    bloqueo del catálogo de versiones (generado por Gradle)
├── gradle.properties
├── gradlew / gradlew.bat       Gradle Wrapper
├── gradle/
│   ├── libs.versions.toml      catálogo de versiones
│   ├── gradle-daemon-jvm.properties
│   └── wrapper/                versión fija de Gradle
└── app/
    ├── build.gradle.kts        configuración del módulo y dependencias
    ├── gradle.lockfile         versiones exactas bloqueadas
    ├── .gitignore
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml
        │   ├── keepRules/rules.keep
        │   ├── res/            recursos (iconos, textos, temas XML)
        │   └── java/com/aarondm/gaincore/
        │       ├── MainActivity.kt
        │       ├── GaincoreApp.kt
        │       ├── core/
        │       │   ├── navigation/   Destination.kt, GaincoreNavHost.kt
        │       │   └── ui/
        │       │       ├── theme/       Color.kt, Type.kt, Spacing.kt, Theme.kt
        │       │       └── components/  GaincoreTopBar.kt, RoutineCard.kt
        │       └── features/
        │           ├── home/       HomeScreen.kt
        │           ├── routines/   RoutinesScreen.kt
        │           └── about/      AboutScreen.kt
        ├── test/                pruebas unitarias
        └── androidTest/         pruebas instrumentadas
```

## 7. Archivos de la raíz

| Archivo | Función | ¿Git? |
|---|---|---|
| `settings.gradle.kts` | Define el nombre del proyecto, los módulos incluidos (`app`) y de dónde se descargan plugins y librerías. | Sí |
| `settings-gradle.lockfile` | Archivo que genera Gradle al activar el bloqueo de dependencias; acompaña a `app/gradle.lockfile`. No se edita a mano. | Sí |
| `build.gradle.kts` (raíz) | Configuración común a todos los módulos. Declara plugins sin aplicarlos. | Sí |
| `gradle.properties` | Ajustes de Gradle (memoria de la JVM, AndroidX). | Sí |
| `gradle/libs.versions.toml` | **Catálogo de versiones**: único sitio donde se declaran las versiones de librerías y plugins. Equivale a la sección de dependencias de un manifiesto. | Sí |
| `gradle/gradle-daemon-jvm.properties` | Indica qué JVM debe usar Gradle. | Sí |
| `gradlew`, `gradlew.bat`, `gradle/wrapper/` | Gradle Wrapper: permite compilar en otra máquina sin instalar Gradle y fija su versión exacta. | Sí |
| `.gitignore` | Evita subir compilados, cachés, la configuración del IDE, secretos y claves de firma. | Sí |
| `.editorconfig` | Reglas de estilo que lee ktlint (por ejemplo, permitir nombres en mayúscula en funciones `@Composable`). | Sí |
| `.env.example` | Plantilla con los nombres de las variables y valores ficticios, para que quien clone el proyecto sepa qué debe configurar. | Sí |
| `.env.local` | Valores reales del entorno local. Gradle lo lee y los expone en `BuildConfig`. | **No** |
| `README.md` | Esta memoria: descripción, instrucciones y documentación técnica. | Sí |

### Lockfile

El lockfile es `app/gradle.lockfile`. Se genera con el bloqueo de dependencias de Gradle (`dependencyLocking { lockAllConfigurations() }` en `app/build.gradle.kts`) y fija las versiones exactas, incluidas las transitivas. Al cambiar una dependencia hay que regenerarlo:

```
./gradlew :app:dependencies --write-locks
```

### `.gitignore`

Ignora cachés y compilados de Gradle, la configuración del IDE (`.idea/`), los archivos `.env` y `.env.local`, las claves de firma (`*.jks`, `*.keystore`) y los artefactos (`*.apk`, `*.aab`). `.env.example` no se ignora a propósito, porque sí se sube.

### Variables de entorno y secretos

`.env.local` se lee en `app/build.gradle.kts` y se inyecta con `buildConfigField` en la clase `BuildConfig`, desde donde el código Kotlin accede a ellas (`BuildConfig.API_BASE_URL`).

**Limitación importante:** este mecanismo evita subir los valores a GitHub, pero **no los oculta dentro del APK**, porque los valores de `BuildConfig` forman parte del código compilado y pueden extraerse descompilando la app. Una clave verdaderamente secreta debería vivir en un servidor intermedio y no en la app.

## 8. Módulo `app` y carpetas de `src`

### Archivos del módulo

| Archivo | Función |
|---|---|
| `app/build.gradle.kts` | Configuración de la app: `applicationId`, `minSdk`, `targetSdk`, Compose, lectura de `.env.local` y dependencias. Es el archivo más importante del módulo. |
| `app/gradle.lockfile` | Versiones exactas bloqueadas (ver sección 7). |
| `app/.gitignore` | Ignora la carpeta `build/` del módulo. |
| `src/main/AndroidManifest.xml` | Declara la app ante Android: nombre, icono, tema, actividad principal y permisos. |
| `src/main/keepRules/rules.keep` | Reglas para que el optimizador no elimine código necesario. No se modifica. |
| `src/main/res/` | Recursos: iconos del launcher, `strings.xml`, `colors.xml` y `themes.xml` (tema XML base de la ventana) y reglas de copia de seguridad. |
| `src/test/` | Pruebas unitarias (se ejecutan en el ordenador). |
| `src/androidTest/` | Pruebas instrumentadas (se ejecutan en un dispositivo o emulador). |

### Carpetas de `src/main/java/com/aarondm/gaincore/`

| Ruta | Función |
|---|---|
| `MainActivity.kt` | **Punto de entrada.** Android la arranca; activa el modo de borde a borde y llama a `setContent { GaincoreApp() }`. |
| `GaincoreApp.kt` | Configuración global de la interfaz: aplica el tema, crea el controlador de navegación y monta el `Scaffold` con la barra superior, la barra inferior y el contenedor de pantallas. |
| `core/navigation/` | Navegación. `Destination.kt` define los tres destinos (ruta, etiqueta e icono) y `GaincoreNavHost.kt` asocia cada ruta con su pantalla. |
| `core/ui/theme/` | **Tema global en un único lugar:** `Color.kt` (paleta verde), `Type.kt` (tipografía), `Spacing.kt` (espaciados) y `Theme.kt` (une los tres en `GaincoreTheme`). |
| `core/ui/components/` | Componentes reutilizables: `GaincoreTopBar` (barra superior con el título de la pantalla) y `RoutineCard` (tarjeta de rutina). |
| `features/home/` | Pantalla de inicio. |
| `features/routines/` | Pantalla con el listado de rutinas (datos de ejemplo por ahora). |
| `features/about/` | Pantalla «Acerca de»: nombre, versión y autor. |

## 9. Arquitectura de `src` y justificación

El código se organiza **por funcionalidad** (feature-based): cada pantalla vive en su propia carpeta de `features/`, y lo compartido (tema, componentes y navegación) vive en `core/`.

**Por qué esta elección:**

1. **Crecimiento previsto.** Las siguientes actividades añaden persistencia (Actividad 2) y APIs (Actividad 3). Cada una afecta sobre todo a una funcionalidad concreta (rutinas, entrenamientos, progreso), y esta estructura permite que el código nuevo viva en su propia carpeta.
2. **Cohesión.** Todo lo que pertenece a una pantalla está junto. Lo que realmente se comparte está separado en `core/`.
3. **Bajo acoplamiento.** Las dependencias van en una sola dirección:

```
MainActivity → GaincoreApp → core/navigation → features/* → core/ui
```

Las carpetas de `features/` **no se importan entre sí**; solo conocen a `core/ui`. El único módulo que conoce todas las pantallas es `core/navigation`, porque su trabajo es conectarlas. Ningún componente de `core/ui` importa nada de `features/`.

Solo existen las carpetas que se usan. Carpetas como `data/`, `domain/` o `services/` se añadirán cuando haya contenido real.

**Alias de ruta (`@/`):** en Kotlin no existe un alias equivalente. Su función la cumplen los **paquetes**: los imports usan siempre la ruta completa (`com.aarondm.gaincore.core.ui.theme.Spacing`), por lo que no hay rutas relativas (`../../`) que se rompan al mover un archivo. Android Studio actualiza esos imports automáticamente al mover un paquete.

## 10. Calidad del código

- **Spotless + ktlint** para formato y estilo de Kotlin, configurado con `.editorconfig`.
- **Android Lint** para el análisis específico de Android.
- **Resultado actual:** `assembleDebug`, `spotlessCheck` y `lint` terminan correctamente (`BUILD SUCCESSFUL`).
- **Pruebas (`test`):** en el equipo donde se desarrolló, el perfil de usuario de Windows contiene una tilde (`C:\Users\AaronDelgadoMartín`), y Gradle fallaba al lanzar el proceso de pruebas (`ClassNotFoundException: ...GradleWorkerMain`) porque su carpeta de caché estaba en esa ruta. Al indicar una carpeta de caché sin caracteres especiales, `./gradlew test` termina con `BUILD SUCCESSFUL` (ver el comando en la sección 5). El fallo era del entorno, no del código.

## 11. Funcionalidad actual

La Actividad 1 entrega el esqueleto navegable de la app:

- Barra superior con el título de la pantalla actual y **barra de navegación inferior** con tres destinos.
- **Inicio:** pantalla de bienvenida.
- **Rutinas:** listado de rutinas de ejemplo con tarjetas reutilizables.
- **Acerca de:** nombre, versión y autor de la aplicación.
- **Tema global** (colores verdes, tipografía y espaciado) definido en un único lugar, `core/ui/theme`.
- **Componentes reutilizables:** `GaincoreTopBar` y `RoutineCard`.

<!-- Capturas: añade tus imágenes en img/ y descomenta las líneas.
| Inicio | Rutinas | Acerca de |
|---|---|---|
| ![Inicio](img/inicio.png) | ![Rutinas](img/rutinas.png) | ![Acerca de](img/acerca.png) |
-->

## 12. Control de versiones

Los cambios se han subido con **commits progresivos** y mensajes descriptivos siguiendo la convención *Conventional Commits* (`feat`, `fix`, `docs`, `build`, `style`, `chore`). Ejemplos:

- `chore: proyecto inicial generado con Android Studio (Empty Activity, Compose)`
- `docs: añadir README con descripción, stack e instrucciones de ejecución`
- `chore: completar .gitignore (IDE, secretos, claves de firma y artefactos) y dejar de versionar .idea`
- `build: leer variables de entorno desde .env.local y exponerlas en BuildConfig`
- `build: añadir Spotless con ktlint y .editorconfig`
- `build: activar bloqueo de dependencias con gradle.lockfile`
- `feat: mover el tema a core/ui/theme y añadir componentes reutilizables`
- `feat: completar navegación base y retirar comprobación temporal de BuildConfig`

El historial completo está en la pestaña **Commits** del repositorio.

## 13. Revisión crítica del esqueleto generado con IA

Se ha aplicado la lista de revisión de la hoja de teoría al proyecto.

| Pregunta de la lista | Conclusión |
|---|---|
| ¿Sobreingeniería? | No. Solo existen las carpetas usadas. Se descartó añadir carpetas vacías de capas futuras. |
| ¿Secretos y configuración local separados? | Sí. `.env.local` está en `.gitignore` y `.env.example` documenta las variables. Limitación: los valores de `BuildConfig` acaban dentro del APK. |
| ¿Fronteras claras en `src`? | Sí. Pantallas en `features/`, piezas compartidas en `core/ui`, navegación en `core/navigation`. |
| ¿Puedo explicar cada archivo? | Sí, están descritos en las secciones 7 y 8. |
| ¿Arrancan los scripts? | `./gradlew assembleDebug` y `./gradlew spotlessCheck` terminan correctamente; el resultado de `lint` y `test` está en la sección 10. |
| ¿Un único lockfile y versiones actuales? | Hay un único lockfile de dependencias (`app/gradle.lockfile`), más el `settings-gradle.lockfile` que genera Gradle. Parte de las versiones que genera la plantilla de Android Studio no son las más recientes (`core-ktx` 1.10.1, `lifecycle-runtime-ktx` 2.6.1, `activity-compose` 1.8.0, `espresso-core` 3.5.1). **Decisión:** no actualizarlas ahora, para no introducir cambios de compatibilidad al cerrar la actividad; se revisarán al empezar la Actividad 2 y se regenerará el lockfile. |
| ¿Primer commit limpio? | No del todo: el primer commit incluyó archivos de `.idea/`, que dependen del equipo de cada persona. Se corrigió añadiendo `/.idea/` al `.gitignore` y ejecutando `git rm -r --cached .idea`. |

Otros hallazgos:

- La plantilla incluía imports con comodín en los tests de ejemplo; ktlint los detectó y se sustituyeron por imports explícitos.
- El primer código de navegación propuesto por la IA usaba iconos de Material sin declarar la dependencia `material-icons-core`; la compilación falló y se añadió la dependencia.
- `./gradlew test` falló en el equipo de desarrollo por la tilde del perfil de usuario (ver sección 10); se resolvió cambiando la carpeta de caché de Gradle.
- Los textos de las pantallas están escritos directamente en el código. Se moverán a `strings.xml` cuando la interfaz se estabilice.

## 14. Registro del uso de la IA

Se ha utilizado Claude como apoyo durante todo el proyecto. La IA propuso el código y yo lo apliqué, comprobé y pregunté las dudas. Las decisiones de diseño (stack, arquitectura, tema) se tomaron respondiendo a preguntas de la IA.

| # | Qué se pidió | Qué generó la IA | Resultado | Por qué |
|---|---|---|---|---|
| 1 | Ayuda para definir la idea y el stack a partir del documento de Desarrollo de Interfaces. | Texto de idea, stack (Kotlin + Jetpack Compose) y destino de publicación. | **Corregido** | La IA señaló que con solo imágenes no se cumplía el mínimo multimedia (imagen + audio o vídeo). Se añadieron vídeos demostrativos de ejercicios. La publicación queda en APK firmado; Google Play se valorará después. |
| 2 | Cómo crear el proyecto y si usar Visual Studio o Android Studio. | Recomendó Android Studio, plantilla Empty Activity y los valores del asistente. | **Aceptado** | Es el IDE oficial y trae SDK, emulador y vista previa de Compose. Visual Studio no tiene soporte real para Kotlin y Compose. |
| 3 | Nombre del paquete. | Propuso `com.aarondelgado.gaincore`. | **Modificado** | Usé `com.aarondm.gaincore` (mi usuario de GitHub). El nombre de la propuesta era orientativo. |
| 4 | Instalar Git y subir el primer commit. | Comandos de `git init` a `git push` y, después, `winget install`. | **Corregido** | La primera instalación con `winget` se quedó parada en la pregunta de aceptar términos de la fuente; se repitió con `--accept-source-agreements --accept-package-agreements`. |
| 5 | URL del repositorio. | Usó `gaincore` en minúsculas. | **Corregido** | El repositorio real se llama `Gaincore`. GitHub avisó de que había cambiado la ubicación y se actualizó con `git remote set-url`. |
| 6 | Error de Gradle: «la ruta del proyecto contiene caracteres no ASCII». | Diagnóstico (la tilde de mi carpeta de usuario) y propuesta de mover el proyecto. | **Aceptado con ajuste** | Como no tengo permisos de administrador, el proyecto se movió a `C:\dev\Gaincore`. Se descartó la alternativa `android.overridePathCheck=true` porque solo silencia el error. |
| 7 | README del proyecto. | Borrador con descripción, stack e instrucciones, ampliado después como memoria completa. | **Modificado** | Revisé que las instrucciones sirvan para clonar y ejecutar en otra máquina. |
| 8 | Revisión del `.gitignore`. | Versión ampliada con `.idea/`, `.env`, `.env.local`, claves de firma y artefactos. | **Aceptado** | El de la plantilla no ignoraba `.env.local` (criterio mínimo de la actividad) y el primer commit había subido archivos de `.idea/`. Se ejecutó `git rm -r --cached .idea`. |
| 9 | Gestión de secretos en Android. | Leer `.env.local` desde Gradle y exponerlo con `buildConfigField` en `BuildConfig`. | **Aceptado con limitación** | Cumple el requisito de no subir secretos. La IA advirtió y entendí que los valores quedan dentro del APK, así que no es protección real de una clave secreta. |
| 10 | Linter y formateador. | Spotless con ktlint y un `.editorconfig` que permite funciones `@Composable` en mayúscula. | **Corregido** | `spotlessCheck` falló por dos imports con comodín en los tests de ejemplo de la plantilla; los sustituí por imports explícitos. |
| 11 | Lockfile. | Dependency locking de Gradle (`gradle.lockfile`). | **Aceptado** | La hoja de teoría lo contempla como opcional en Android. Se activó para cumplir la rúbrica. Hay que regenerarlo con `--write-locks` al cambiar dependencias. |
| 12 | Alias `@/` hacia `src/`. | Explicó que en Kotlin no existe y que el paquete cumple esa función. | **Aceptado** | Los imports usan siempre la ruta completa del paquete. Queda justificado en la sección 9. |
| 13 | Arquitectura de `src` y navegación (tres pantallas, dos componentes, tema). | Estructura por funcionalidad, tema verde, barra inferior con tres destinos y todo el código. | **Corregido** | La compilación falló con `Unresolved reference 'icons'`: la IA asumió que los iconos de Material venían incluidos con Material 3. Se añadió la dependencia `material-icons-core` al catálogo y al lockfile. |
| 14 | Documentación técnica y revisión crítica. | Borradores de las secciones de arquitectura, revisión y este registro. | **Modificado** | Se integraron en este README y se revisó cada dato antes de darlo por bueno. |
| 15 | Fallo de `./gradlew test` (`ClassNotFoundException: ...GradleWorkerMain`). | Diagnóstico: la ruta con tilde de la caché de Gradle, y prueba con `GRADLE_USER_HOME` en una ruta sin caracteres especiales. | **Aceptado, comprobado** | La IA lo planteó como hipótesis probable, no como certeza. Al ejecutarlo, `test` terminó con `BUILD SUCCESSFUL`, lo que confirmó la causa. |

## 15. Limitaciones y trabajo futuro

**Limitaciones actuales**

- Los datos de rutinas son de ejemplo y no se guardan.
- Los textos de las pantallas están en el código; se moverán a `strings.xml`.
- Algunas versiones de `libs.versions.toml` proceden de la plantilla de Android Studio y no son las más recientes.
- Los valores de `BuildConfig` van dentro del APK (ver sección 7).
- En equipos Windows con tildes en el perfil de usuario, las pruebas necesitan una caché de Gradle en una ruta sin caracteres especiales (ver sección 5).

**Próximas actividades**

- **Actividad 2:** modelo de datos, contenido multimedia (imágenes y vídeos) y persistencia local.
- **Actividad 3:** APIs, servicios externos y gestión de datos remotos.
- **Actividad 4:** compilación, APK firmado y despliegue.

## 16. Referencias

- Android Developers. (s. f.). *Jetpack Compose*. Google. https://developer.android.com/develop/ui/compose/documentation
- Design Council. (s. f.). *Framework for innovation*. https://designcouncil.org.uk/our-resources/framework-for-innovation
- Google. (s. f.). *What's Material?* Material Design. https://m3.material.io/get-started
- Grand View Research. (2026). *Fitness apps market size to reach $33.58 billion by 2033* [Comunicado de prensa]. https://www.grandviewresearch.com/press-release/global-fitness-app-market
- Nielsen, J. (s. f.). *10 usability heuristics for user interface design*. Nielsen Norman Group. https://www.nngroup.com/articles/ten-usability-heuristics/
- Yang, Y., Boulton, E., & Todd, C. (2022). Measurement of adherence to mHealth physical activity interventions and exploration of the factors that affect the adherence: Scoping review and proposed framework. *Journal of Medical Internet Research, 24*(6), e30817. https://doi.org/10.2196/30817
- Zuniga Dourado, V., & Kim, J. (2023). Editorial: Use of smartphone applications to increase physical activity and fitness, volume II. *Frontiers in Public Health, 11*, 1190566. https://doi.org/10.3389/fpubh.2023.1190566