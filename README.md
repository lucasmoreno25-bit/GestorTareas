# Gestor de Tareas

Aplicación Android para crear y organizar tareas personales. Está desarrollada en Kotlin con Jetpack Compose y guarda las tareas en el dispositivo.

## Funcionalidades

- Crear, editar y eliminar tareas.
- Marcar tareas como pendientes o completadas.
- Asignar prioridad y añadir una descripción opcional.
- Filtrar para mostrar solo las tareas pendientes; la preferencia se conserva.
- Consultar tareas de ejemplo desde JSONPlaceholder y mostrar estados de carga, error y reintento. Los datos de la API no se guardan junto a las tareas personales.
- Compartir una tarea usando las aplicaciones compatibles del dispositivo.

## Organización del proyecto

- `app/src/main/java/.../model`: modelos y validación.
- `app/src/main/java/.../data`: base de datos Room y repositorio.
- `app/src/main/java/.../prefs`: preferencias con DataStore.
- `app/src/main/java/.../network`: cliente Retrofit y modelos de respuesta.
- `app/src/main/java/.../ui`: pantallas Compose y ViewModels.
- `app/src/main/res`: recursos y temas.
- `app/src/main/AndroidManifest.xml`: configuración de la aplicación y permiso de Internet.

## Bibliotecas y herramientas

- Kotlin 2.0.20 y Android Gradle Plugin 8.5.2.
- Jetpack Compose, Material 3 y Activity Compose 1.9.2.
- AndroidX Lifecycle 2.8.6.
- Room 2.6.1 con KSP.
- Preferences DataStore 1.1.1.
- Retrofit 2.11.0 y Gson converter 2.11.0.
- Kotlin Coroutines Android 1.8.1.

Las versiones y dependencias están declaradas en `build.gradle.kts` y `app/build.gradle.kts`.

## Abrir y ejecutar

1. Abrir en Android Studio la carpeta que contiene `settings.gradle.kts` (la carpeta `GestorTareas`, no la carpeta exterior del ZIP).
2. Esperar a que termine la sincronización de Gradle. Se requiere JDK 17 y Android SDK 34.
3. Crear o seleccionar un emulador Android, o conectar un dispositivo con depuración USB activada.
4. Seleccionar la configuración `app` y pulsar ▶ **Run**.

Para generar el APK de depuración desde Android Studio: **Build > Build Bundle(s) / APK(s) > Build APK(s)**. También se puede ejecutar `gradlew.bat assembleDebug` en Windows desde la carpeta del proyecto. El APK generado queda en `app/build/outputs/apk/debug/app-debug.apk`.

## APK de depuración

Se incluye una copia del APK de depuración en [`entrega/app-debug.apk`](entrega/app-debug.apk). Si se vuelve a compilar la aplicación, sustituir este archivo por la versión más reciente.

## Emuladores utilizados

Completar esta tabla con los dos emuladores realmente usados. Los datos se consultan en Android Studio > Device Manager; no se deben inventar.

| Emulador | Dispositivo / perfil | Versión Android (API) | Resolución | Observaciones |
|---|---|---|---|---|
| 1 | Pendiente de completar | Pendiente | Pendiente | Pendiente |
| 2 | Pendiente de completar | Pendiente | Pendiente | Pendiente |

## Pruebas realizadas

Rellenar el resultado tras ejecutar cada prueba en los emuladores. No marcar como correcta una prueba que no se haya hecho.

| Prueba | Resultado esperado | Resultado obtenido |
|---|---|---|
| Crear una tarea válida | Se guarda y aparece en el listado | Pendiente de ejecutar |
| Validar un título inválido | Se muestra el error y no se guarda | Pendiente de ejecutar |
| Editar y eliminar una tarea | Los cambios se reflejan en el listado | Pendiente de ejecutar |
| Marcar tarea completada y activar el filtro | La tarea cambia de estado y el filtro muestra pendientes | Pendiente de ejecutar |
| Cerrar y abrir la app | Las tareas guardadas siguen disponibles | Pendiente de ejecutar |
| Consultar la API con conexión | Se muestran tareas de ejemplo | Pendiente de ejecutar |
| Consultar la API sin conexión | Se informa del error y se puede reintentar | Pendiente de ejecutar |
| Compartir una tarea | Se abre el selector de aplicaciones compatibles | Pendiente de ejecutar |

## Capturas de pantalla

Añadir al menos cuatro capturas reales en `capturas/` y mantener estos nombres o actualizar los enlaces:

1. Listado principal: `capturas/listado.png`.
2. Formulario de creación: `capturas/crear-tarea.png`.
3. Consulta correcta a la API: `capturas/api.png`.
4. Interacción relevante (por ejemplo, filtro, edición o compartir): `capturas/interaccion.png`.

## Enlaces de entrega

- Repositorio GitHub: **añadir aquí el enlace**. Debe ser público o dar acceso a `manuel.granados@eusa.es`.
- Chat de IA usado durante el desarrollo: **añadir aquí el enlace compartible al chat**.

## Incidencias conocidas y aspectos pendientes

- Completar las configuraciones de los dos emuladores, los resultados de pruebas y las capturas después de ejecutar la app.
- Añadir los enlaces reales del repositorio GitHub y del chat de IA antes de entregar.
- La consulta a JSONPlaceholder necesita conexión a Internet.
  
# Capturas de pantalla
## Listado general
<img width="400" height="887" alt="image" src="https://github.com/user-attachments/assets/8d9ed3ed-5d58-46d9-b21a-bf93a06a2ebe" />

## Formulario de creación
<img width="409" height="882" alt="image" src="https://github.com/user-attachments/assets/146c66ab-d3ef-4a40-862b-98dd5d0d5df5" />

## Consulta a la API
<img width="390" height="860" alt="image" src="https://github.com/user-attachments/assets/49f4f8c7-0087-44a7-bc9a-40bce761ca12" />

## Interacción relevante
Marcar como completada una tarea.

<img width="391" height="878" alt="image" src="https://github.com/user-attachments/assets/fd17e9ca-a826-4210-967e-b78f12035b86" />


