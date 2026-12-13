# Recorte de bordes blancos en las imágenes de Nook & Ink

Este documento explica por qué algunas decoraciones de la estantería parecían "levitar" y cómo se corrige recortando el borde blanco de los archivos de imagen. Es una herramienta de **desarrollo**: no cambia el código Kotlin de la aplicación.

## 1. El problema

Las decoraciones se dibujan con `ContentScale.Fit` y `alignment = Alignment.BottomCenter`, de forma que el borde inferior del **archivo** coincide con la tabla de madera de la balda. Pero el archivo y el dibujo que hay dentro no son lo mismo:

- `gato.png` tiene el dibujo casi pegado al borde inferior, por eso apoya bien.
- `botella.png` (la decoración del barco) tenía una franja blanca grande abajo. Compose alinea el archivo, así que esa franja blanca se interponía entre el barco y la tabla y parecía que flotaba.

Alinear la imagen, quitar el `offset` o añadir un "escalón" detrás no arreglaba el problema, porque el espacio en blanco estaba **dentro del PNG**. La solución definitiva es recortar el archivo una vez.

## 2. Archivos incluidos

| Archivo | Qué es |
|---|---|
| [`tools/recortar.ps1`](../tools/recortar.ps1) | Script de PowerShell que recorta el borde blanco o transparente de una imagen. |
| [`tools/RecortarBlanco.bat`](../tools/RecortarBlanco.bat) | Envoltorio para Windows: arrastras una imagen encima y se ejecuta el script. |

No necesitas instalar nada: Windows incluye PowerShell y la librería `System.Drawing` que usa el script.

## 3. Uso recomendado: arrastrar y soltar

1. Coloca `recortar.ps1` y `RecortarBlanco.bat` en la misma carpeta.
2. Arrastra una imagen desde el Explorador de Windows y suéltala encima de `RecortarBlanco.bat`.
3. Aparece una ventana de comandos. Al terminar verás `Recortado: C:\...\imagen.png`.
4. Pulsa una tecla para cerrar la ventana.

El archivo original se sobrescribe con la versión recortada, conservando su formato (`.png` o `.jpg`).

Si haces doble clic sin arrastrar ninguna imagen, el `.bat` muestra un aviso y no hace nada.

## 4. Uso desde PowerShell

Si prefieres ejecutarlo a mano:

```powershell
powershell.exe -NoProfile -ExecutionPolicy Bypass -File ".\tools\recortar.ps1" -Ruta "C:\Users\manuf\Downloads\botella.png"
```

O, si ya estás en una sesión de PowerShell:

```powershell
& ".\tools\recortar.ps1" -Ruta ".\app\src\main\res\drawable\botella.png"
```

### Parámetros

| Parámetro | Tipo | Obligatorio | Por defecto | Descripción |
|---|---|---|---|---|
| `-Ruta` | `string` | Sí | — | Ruta completa del archivo de imagen. Ponla entre comillas si tiene espacios. |
| `-Umbral` | `int` | No | `245` | Umbral para decidir qué píxeles son fondo. Valores más bajos recortan más; valores más altos recortan menos. |

Ejemplos con umbral:

```powershell
# Recorta menos: conserva zonas casi blancas del dibujo
& ".\tools\recortar.ps1" -Ruta ".\gato.png" -Umbral 250

# Recorta más: elimina también grises claros
& ".\tools\recortar.ps1" -Ruta ".\botella.png" -Umbral 230
```

Para cambiar el umbral del método de arrastrar y soltar, edita `RecortarBlanco.bat` y añade `-Umbral 230` al final de la línea de `powershell.exe`.

## 5. Qué hace exactamente el script

1. Abre la imagen con `System.Drawing.Bitmap`.
2. Recorre todos los píxeles y guarda las coordenadas mínimas y máximas de los píxeles que considera "contenido".
3. Un píxel es contenido si cumple las dos condiciones:
   - su opacidad es mayor que 10 (`$p.A -gt 10`), y
   - al menos uno de sus canales rojo, verde o azul es menor que `$Umbral`.
4. Calcula el rectángulo que envuelve ese contenido y clona la imagen dentro de él.
5. Guarda el resultado en un archivo temporal y después lo mueve encima del original con `Move-Item -Force`.

El archivo temporal es necesario porque no se puede sobrescribir un archivo mientras `Bitmap` lo tiene abierto. Por eso se llama a `Dispose()` antes de moverlo.

El formato de salida se elige según la extensión original: `.png` se guarda como PNG y `.jpg`/`.jpeg` como JPEG. Si no se encuentra ningún píxel de contenido, el script avisa con `No hay contenido recortable en ...` y no modifica nada.

## 6. Cómo se integra en la aplicación

Después de recortar la imagen no hay que tocar ningún archivo Kotlin. La app ya tiene esto en `PantallaDecoracion.kt` y `PantallaEstanteria.kt`:

```kotlin
AsyncImage(
    model = decoracion.url,
    contentDescription = decoracion.nombre,
    alignment = Alignment.BottomCenter,
    contentScale = ContentScale.Fit,
    modifier = Modifier.fillMaxWidth().height(120.dp)
)
```

Como el PNG ya no tiene margen blanco, `Alignment.BottomCenter` hace que el dibujo apoye exactamente sobre la tabla de madera. Lo mismo vale para las decoraciones públicas (`R.drawable.gato`, `R.drawable.planta` y `R.drawable.botella`) y para las que el usuario añade por URL.

### Decoraciones por URL

Las imágenes de servicio como `https://picsum.photos/seed/nook/400/400` llenan el encuadre y no tienen borde blanco: funcionan bien sin recortar. Si una URL elegida por el usuario tiene margen blanco propio, la decoración volverá a parecer levantada; en ese caso conviene elegir otra URL o recortar esa imagen antes de usarla.

## 7. Cuándo usarlo y cuándo no

| Imagen | ¿Recortar? |
|---|---|
| Dibujos o PNG con fondo blanco o transparente (gato, planta, barco) | Sí |
| Iconos o capturas con fondo blanco | Sí |
| Fotos con nieve, paredes blancas o cielo muy claro | No: puede recortar parte del motivo |
| Imágenes con sombras suaves o bordes casi blancos | Con cuidado: prueba con `-Umbral 250` |
| GIF animado | Solo procesa el primer fotograma |
| Imágenes muy grandes (4000×4000 o más) | El bucle `GetPixel` va lento |
| JPEG en modo CMYK | Puede fallar; conviene convertirlo a RGB o PNG antes |

## 8. Solución de problemas

| Síntoma | Causa probable | Solución |
|---|---|---|
| Windows muestra una advertencia al arrastrar | Archivo descargado o marcado como bloqueado | Clic derecho sobre el `.bat` → Propiedades → Desbloquear → Aplicar |
| Sale `No hay contenido recortable en ...` | La imagen es completamente blanca, transparente o muy tenue | Baja el umbral, por ejemplo `-Umbral 230` |
| La imagen sigue pareciendo levantada | El margen blanco no se recortó lo suficiente | Baja el umbral y vuelve a ejecutar |
| Se recorta parte del dibujo | El umbral es demasiado bajo | Sube el umbral, por ejemplo `-Umbral 250` |
| La ventana se cierra antes de leer el mensaje | Falta el `pause` en el `.bat` | Asegúrate de que la última línea del `.bat` sea `pause` |
| No encuentra el `.ps1` | Los dos archivos están en carpetas distintas | Pon `recortar.ps1` y `RecortarBlanco.bat` juntos; el `.bat` usa `%~dp0` |

## 9. Notas para el desarrollo

- Esta herramienta es **de uso puntual**: se ejecuta una vez sobre el archivo de imagen y se commitea la imagen ya recortada.
- No añade dependencias al proyecto Android: no hay librerías nuevas en Gradle ni permisos nuevos en el `AndroidManifest`.
- No se hace procesamiento de imágenes en Kotlin en tiempo de ejecución, porque Coil no sabe dónde termina el dibujo dentro de un PNG con margen; recortar el archivo es más sencillo y no penaliza la app.
- Si quieres enlazar esta guía desde el README principal, añade una línea como:

```markdown
- [Recorte de bordes blancos en las imágenes](docs/RECORTE_IMAGENES.md)
```
