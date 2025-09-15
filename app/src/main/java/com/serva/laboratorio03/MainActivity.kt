package com.serva.laboratorio03

import android.os.Bundle
import android.text.style.BackgroundColorSpan
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.serva.laboratorio03.ui.theme.Laboratorio03Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Laboratorio03Theme {
                // 👇 Cambia esta línea para probar un ejemplo distinto
                EjemploColumn()
            }
        }
    }
}

/* ================ CONTENEDORES ================ */

@Composable
fun EjemploColumn() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceAround,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Elemento 1", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("Elemento 2", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("Elemento 3", fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview
@Composable
fun PreviewEjemploColumn() { EjemploColumn() }

@Composable
fun EjemploRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFF9C4)) // Amarillo claro
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Text("A", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("B", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text("C", fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Preview
@Composable
fun PreviewEjemploRow() { EjemploRow() }

@Composable
fun EjemploLazyColumn() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFD1C4E9)) // Lila claro
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(10) { index ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFCCBC)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("Elemento $index")
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewEjemploLazyColumn() { EjemploLazyColumn() }

@Composable
fun EjemploLazyRow() {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFC8E6C9)) // Verde claro
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(10) { index ->
            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFF81D4FA)),
                modifier = Modifier.size(80.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("Item $index")
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewEjemploLazyRow() { EjemploLazyRow() }

@Composable
fun EjemploLazyGrid() {
    LazyVerticalGrid(columns = GridCells.Fixed(2)) {
        items(6) { index ->
            Card(
                modifier = Modifier
                    .padding(8.dp)
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF59D))
            ) {
                Text("Grid $index", modifier = Modifier.padding(16.dp))
            }
        }
    }
}

@Preview
@Composable
fun PreviewEjemploLazyGrid() { EjemploLazyGrid() }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjemploScaffold() {
    Scaffold(
        topBar = { SmallTopAppBar(title = { Text("TopAppBar") }) },
        bottomBar = { BottomAppBar { Text("BottomBar") } }
    ) { inner ->
        Column(modifier = Modifier.padding(inner)) {
            Text("Contenido del Scaffold", modifier = Modifier.padding(16.dp))
        }
    }
}

@Composable
fun SmallTopAppBar(title: @Composable () -> Unit) {
    TODO("Not yet implemented")
}

@Preview
@Composable
fun PreviewEjemploScaffold() { EjemploScaffold() }

@Composable
fun EjemploSurface() {
    Surface(
        color = Color(0xFF81D4FA),
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Soy un Surface", modifier = Modifier.padding(16.dp))
    }
}

@Preview
@Composable
fun PreviewEjemploSurface() { EjemploSurface() }

/* ================ CONTROLES ================ */

@Composable
fun EjemploButton() {
    Button(onClick = {}) { Text("Click me") }
}

@Preview
@Composable
fun PreviewEjemploButton() { EjemploButton() }

@Composable
fun EjemploCheckbox() {
    var checked by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .background(Color(0xFFFFF9C4)) // amarillo claro
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Text("Acepto términos")
    }
}

@Preview
@Composable
fun PreviewEjemploCheckbox() { EjemploCheckbox() }

@Composable
fun EjemploRadioButton() {
    var selected by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .background(Color(0xFFC8E6C9)) // verde claro
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = { selected = !selected })
        Text("Opción A")
    }
}

@Preview
@Composable
fun PreviewEjemploRadioButton() { EjemploRadioButton() }

@Composable
fun EjemploOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .background(Color(0xFFFFCCBC)) // naranja claro
            .padding(8.dp)
    ) {
        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Nombre") }
        )
    }
}

@Preview
@Composable
fun PreviewEjemploOutlinedTextField() { EjemploOutlinedTextField() }

@Composable
fun EjemploSwitch() {
    var checked by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier
            .background(Color(0xFFB3E5FC)) // celeste
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Switch(checked = checked, onCheckedChange = { checked = it })
        Text(if (checked) "Activado" else "Desactivado")
    }
}

@Preview
@Composable
fun PreviewEjemploSwitch() { EjemploSwitch() }

@Composable
fun EjemploSlider() {
    var value by remember { mutableStateOf(0f) }
    Column(
        modifier = Modifier
            .background(Color(0xFFD1C4E9)) // lila claro
            .padding(8.dp)
    ) {
        Slider(value = value, onValueChange = { value = it })
        Text("Valor: ${"%.2f".format(value)}")
    }
}

@Preview
@Composable
fun PreviewEjemploSlider() { EjemploSlider() }

@Composable
fun EjemploCard() {
    Card(
        modifier = Modifier.padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFC5E1A5))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Soy una Card")
            Text("Con más de un elemento")
        }
    }
}

@Preview
@Composable
fun PreviewEjemploCard() { EjemploCard() }

@Composable
fun EjemploSnackbar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFFFCDD2)) // rojo claro
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Snackbar { Text("Hola, soy un Snackbar") }
    }
}

@Preview
@Composable
fun PreviewEjemploSnackbar() { EjemploSnackbar() }

@Composable
fun EjemploFAB() {
    FloatingActionButton(onClick = {}) { Text("+") }
}

@Preview
@Composable
fun PreviewEjemploFAB() { EjemploFAB() }

@Composable
fun EjemploIcon() {
    Box(
        modifier = Modifier
            .size(120.dp) // área más grande
            .background(Color(0xFFFFF59D)), // amarillo pastel
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(android.R.drawable.ic_menu_camera),
            contentDescription = "Ícono de cámara",
            tint = Color(0xFF0D47A1), // azul fuerte
            modifier = Modifier.size(64.dp) // tamaño grande
        )
    }
}

@Preview
@Composable
fun PreviewEjemploIcon() { EjemploIcon() }


@Composable
fun EjemploProgressBar() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFE1BEE7)) // lila pastel
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Cargando datos...", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        CircularProgressIndicator(
            color = Color(0xFF4A148C), // morado oscuro
            strokeWidth = 6.dp,
            modifier = Modifier.size(60.dp)
        )
    }
}

@Preview
@Composable
fun PreviewEjemploProgressBar() { EjemploProgressBar() }


@Composable
fun EjemploAlertDialog() {
    AlertDialog(
        onDismissRequest = {},
        confirmButton = { Button(onClick = {}) { Text("OK") } },
        title = { Text("Alerta") },
        text = { Text("Este es un AlertDialog") }
    )
}

@Preview
@Composable
fun PreviewEjemploAlertDialog() { EjemploAlertDialog() }
