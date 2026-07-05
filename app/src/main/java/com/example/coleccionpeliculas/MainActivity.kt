package com.example.coleccionpeliculas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coleccionpeliculas.ui.theme.ColeccionPeliculasTheme

data class Pelicula(
    val titulo: String,
    val director: String,
    val año: String,
    val genero: String,
    val duracion: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ColeccionPeliculasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaPeliculas()
                }
            }
        }
    }
}

@Composable
fun PantallaPeliculas() {
    var titulo by remember { mutableStateOf("") }
    var director by remember { mutableStateOf("") }
    var año by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var duracion by remember { mutableStateOf("") }

    val listaPeliculas = remember { mutableStateListOf<Pelicula>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Registro de peliculas",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Titulo") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = director,
            onValueChange = { director = it },
            label = { Text("Director") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = año,
            onValueChange = { año = it },
            label = { Text("Año de lanzamiento") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = genero,
            onValueChange = { genero = it },
            label = { Text("Genero") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = duracion,
            onValueChange = { duracion = it },
            label = { Text("Duracion") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if (
                    titulo.isNotBlank() &&
                    director.isNotBlank() &&
                    año.isNotBlank() &&
                    genero.isNotBlank() &&
                    duracion.isNotBlank()
                ) {
                    val nuevaPelicula = Pelicula(
                        titulo = titulo,
                        director = director,
                        año = año,
                        genero = genero,
                        duracion = duracion
                    )

                    listaPeliculas.add(nuevaPelicula)

                    titulo = ""
                    director = ""
                    año = ""
                    genero = ""
                    duracion = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar pelicula")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Lista de peliculas",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(listaPeliculas) { pelicula ->
                ItemPelicula(
                    pelicula = pelicula,
                    eliminar = {
                        listaPeliculas.remove(pelicula)
                    }
                )
            }
        }
    }
}

@Composable
fun ItemPelicula(
    pelicula: Pelicula,
    eliminar: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = pelicula.titulo,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    DatoPelicula("Director: ${pelicula.director}")
                }

                item {
                    DatoPelicula("Año: ${pelicula.año}")
                }

                item {
                    DatoPelicula("Genero: ${pelicula.genero}")
                }

                item {
                    DatoPelicula("Duracion: ${pelicula.duracion}")
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = eliminar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Eliminar")
            }
        }
    }
}

@Composable
fun DatoPelicula(texto: String) {
    Card {
        Row(
            modifier = Modifier.padding(8.dp)
        ) {
            Text(texto)
        }
    }
}