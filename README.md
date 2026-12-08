# Nook & Ink

Versión 1.4 · Navegación entre pantallas

## Resumen

Nook & Ink es una aplicación de biblioteca personal hecha con Jetpack Compose. En esta versión se ha consolidado la navegación principal, se ha personalizado el menú lateral y se ha añadido el acceso con Google.

La app mantiene el CRUD en memoria de la versión 1.2 y la autenticación con correo y contraseña de la versión 1.3.

## Funciones principales

- CRUD de libros en memoria: añadir, editar y borrar.
- Acceso con correo y contraseña mediante Firebase Authentication.
- Acceso con Google mediante Credential Manager.
- Modo invitado con acceso de solo lectura.
- Navegación con `NavHost` y dos grupos de pantallas: acceso y área principal.
- Menú lateral con foto, nombre y correo del usuario.
- Menú lateral abierto con la cuerda del prototipo.
- Barra superior con título de la pantalla actual, botón de añadir libro y menú de opciones.
- Barra inferior con las secciones estantería y libro.
- Selector de color de fondo para la estantería.
- Decoraciones por balda: gato, planta, botella o hueco vacío.
- Tema claro y oscuro con los colores del proyecto.

## Archivos nuevos o importantes

- `ui/AppPantallas.kt`: navegación principal, barras y diálogos.
- `ui/BarraSuperior.kt`: barra superior.
- `ui/BarraInferior.kt`: barra inferior.
- `ui/MenuLateral.kt`: menú lateral personalizado.
- `ui/dialogos/DialogoDecoracion.kt`: diálogo para elegir la decoración de cada balda.
- `data/AuthRepository.kt`: acceso con Firebase y Google.
- `ui/autenticacion/`: pantallas y ViewModel de autenticación.

## Configuración

El archivo `google-services.json` no está en el repositorio porque contiene configuración de Firebase. Para ejecutar la app, colócalo en:

```text
app/google-services.json
