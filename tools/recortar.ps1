param(
    [Parameter(Mandatory = $true)][string]$Ruta,
    [int]$Umbral = 245
)

Add-Type -AssemblyName System.Drawing

$img = [System.Drawing.Bitmap]::FromFile($Ruta)
$ancho = $img.Width
$alto = $img.Height
$minX = $ancho; $minY = $alto; $maxX = -1; $maxY = -1

for ($y = 0; $y -lt $alto; $y++) {
    for ($x = 0; $x -lt $ancho; $x++) {
        $p = $img.GetPixel($x, $y)
        if ($p.A -gt 10 -and ($p.R -lt $Umbral -or $p.G -lt $Umbral -or $p.B -lt $Umbral)) {
            if ($x -lt $minX) { $minX = $x }
            if ($x -gt $maxX) { $maxX = $x }
            if ($y -lt $minY) { $minY = $y }
            if ($y -gt $maxY) { $maxY = $y }
        }
    }
}

if ($maxX -lt 0) {
    $img.Dispose()
    Write-Host "No hay contenido recortable en $Ruta"
    return
}

$rect = New-Object System.Drawing.Rectangle($minX, $minY, ($maxX - $minX + 1), ($maxY - $minY + 1))
$recortada = $img.Clone($rect, $img.PixelFormat)

$esJpg = $Ruta -match '\.jpe?g$'
$formato = if ($esJpg) {
    [System.Drawing.Imaging.ImageFormat]::Jpeg
} else {
    [System.Drawing.Imaging.ImageFormat]::Png
}
$extension = if ($esJpg) { '.jpg' } else { '.png' }
$destino = [System.IO.Path]::ChangeExtension($Ruta, $extension)
$temp = "$destino.tmp"

$recortada.Save($temp, $formato)
$recortada.Dispose()
$img.Dispose()
Move-Item -Force $temp $destino

Write-Host "Recortado: $destino"
