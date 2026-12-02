# Gaincore

Aplicación Android para registrar entrenamientos de fuerza: crea rutinas, anota series, repeticiones y cargas durante la sesión y consulta tu progreso.

Proyecto de la asignatura Programación Multimedia y Dispositivos Móviles (PMDM), DAM 2.º curso.

## Descripción

Quienes entrenan con pesas suelen apuntar sus series en las notas del móvil o en hojas de cálculo, lo que dificulta ver su evolución y repetir rutinas. Gaincore ofrece una herramienta sencilla, con pocas pantallas y pocos toques para anotar los datos.

**Público objetivo:** personas que entrenan con pesas en el gimnasio.

**Contenido multimedia:**
- Imágenes de ejercicios (miniaturas en listados y rutinas).
- Vídeos demostrativos cortos de la técnica de cada ejercicio.

**Fuera de alcance:** nutrición, inteligencia artificial y funciones sociales.

## Estado del proyecto

Actividad 1 (anatomía del proyecto): estructura base, navegación entre pantallas, componentes reutilizables y tema global. Las siguientes actividades añaden persistencia, multimedia, APIs y publicación.

## Stack tecnológico

- **Lenguaje:** Kotlin
- **Interfaz:** Jetpack Compose con Material Design 3
- **Compilación:** Gradle (Kotlin DSL) con catálogo de versiones
- **SDK:** minSdk 26 (Android 8.0)
- **Publicación prevista:** APK firmado

## Requisitos

- [Android Studio](https://developer.android.com/studio) (versión estable reciente). Incluye el JDK y el SDK de Android necesarios.
- [Git](https://git-scm.com/)
- Un emulador de Android (Android Studio) o un móvil Android con depuración USB.

## Instalación y ejecución

1. Clona el repositorio:
   ```bash
   git clone https://github.com/aarondm7/Gaincore.git
   ```
2. Abre Android Studio y elige **Open** sobre la carpeta `Gaincore`.
3. Espera a que termine la sincronización de Gradle (la primera vez descarga dependencias).
4. Crea un emulador en **Tools → Device Manager → Create Device** (por ejemplo, un Pixel con una imagen de sistema reciente) o conecta un móvil Android.
5. Pulsa **Run** (▶) con el módulo `app` seleccionado.

Desde terminal también se puede compilar con:

```bash
./gradlew assembleDebug
```

(en Windows: `gradlew.bat assembleDebug`).

## Autor

Aarón Delgado Martín