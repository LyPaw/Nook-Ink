package com.example.nookink.ui.formulario

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nookink.ui.dialogos.FormField
import com.example.nookink.ui.dialogos.PaletaLomo
import com.example.nookink.ui.dialogos.SelectorDeColor
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import com.example.nookink.ui.theme.AppBibliotecaTheme

// Pantalla para añadir un libro (la otra forma es el diálogo del libro "+").
@Composable
fun PantallaFormulario(
    onCancelar: () -> Unit,
    onGuardar: (titulo: String, tituloLomo: String, descripcion: String, colorLomo: Color, valoracion: Double, imagen: String) -> Unit
) {
    var titulo by rememberSaveable { mutableStateOf("") }
    var tituloLomo by rememberSaveable { mutableStateOf("") }
    var descripcion by rememberSaveable { mutableStateOf("") }
    var valoracion by rememberSaveable { mutableStateOf("") }
    var showErrors by rememberSaveable { mutableStateOf(false) }
    var colorLomo by rememberSaveable { mutableIntStateOf(PaletaLomo.first().toArgb()) }
    var imagen by rememberSaveable { mutableStateOf("") }
    val nota = valoracion.replace(',', '.').toDoubleOrNull()
    val errores = validarFormulario(titulo, tituloLomo, descripcion, valoracion)
    val isFormValid = errores.titulo == null && errores.tituloLomo == null &&
            errores.descripcion == null && errores.valoracion == null

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) { innerPadding ->


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Nuevo libro", fontSize = 28.sp, fontWeight = FontWeight.Bold)

            FormField(titulo, { titulo = it }, "Título *", if (showErrors) errores.titulo else null)
            FormField(tituloLomo, { tituloLomo = it }, "Texto del lomo *", if (showErrors) errores.tituloLomo else null)
            FormField(descripcion, { descripcion = it }, "Descripción *", if (showErrors) errores.descripcion else null)
            SelectorDeColor(colorLomo) { colorLomo = it }
            FormField(valoracion, { valoracion = it }, "Valoración (0 a 5) *", if (showErrors) errores.valoracion else null)
            FormField(imagen, { imagen = it }, "URL de la portada (opcional)")

            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(onClick = onCancelar, modifier = Modifier.weight(1f)) { Text("Cancelar") }
                Button(
                    onClick = {
                        if (isFormValid && nota != null) {
                            onGuardar(titulo.trim(), tituloLomo.trim(), descripcion.trim(), Color(colorLomo), nota, imagen.trim())
                        } else {
                            showErrors = true
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) { Text("Guardar") }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun PantallaFormularioPreview() {
    AppBibliotecaTheme {
        PantallaFormulario(
            onCancelar = {},
            onGuardar = { _, _, _, _, _, _ -> }
        )
    }
}