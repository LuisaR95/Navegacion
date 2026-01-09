package com.example.navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable

import androidx.compose.material3.*
import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp





class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NavGraph()
        }
    }
}

data class  Producto(val id: Int, val nombre: String, val precio: Double, val descripcion: String)

val productosData = listOf(
    Producto(1, "Portatil", 999.99, "Excelente calidad"),
    Producto(2, "Ratón", 29.99, "Muy bueno"),
    Producto(3, "Teclado", 79.99, "Gran recomendacion")

)

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun ListaProductoScreen(onProductoClick: (Int) -> Unit){

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(title = {Text("Productos")})

        LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {

            items(productosData){ producto ->
                ProductoRow(
                    producto= producto,
                    onClick = { onProductoClick(producto.id) }
                )
            }
        }
    }
}

@Composable
fun ProductoRow(producto: Producto, onClick: ()-> Unit){

    Card(modifier = Modifier.fillMaxWidth().clickable(onClick=onClick)) {

        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = producto.nombre, fontSize = 18.sp)
            Text(text = "\$${producto.precio}", fontSize = 14.sp)
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleProductosScreen(productoId: Int, onBack: () -> Unit){
    val producto = productosData.find {it.id == productoId}?: return

    Column(modifier = Modifier.fillMaxSize()){
        TopAppBar(
            title = {Text(producto.nombre)},
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Atras")
                }
            }

        )
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Text(text = "\$${producto.precio}", fontSize = 36.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = producto.descripcion, fontSize = 16.sp)

        }
    }
}
