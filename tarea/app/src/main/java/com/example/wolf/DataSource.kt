package com.example.wolf

class DataSource {
    fun loadWolves(): List<Wolf> {
        return listOf(
            Wolf("Lobo Gris", 4, "Es fuerte y vive en manada."),
            Wolf("Lobo Blanco", 3, "Tiene pelaje claro y es muy rapido."),
            Wolf("Lobo Negro", 5, "Es silencioso y buen cazador."),
            Wolf("Lobo Artico", 2, "Vive en zonas frias."),
            Wolf("Lobo Rojo", 6, "Es poco comun y muy resistente."),
            Wolf("Lobo Joven", 1, "Esta aprendiendo a cazar."),
            Wolf("Lobo Alfa", 7, "Guia a la manada."),
            Wolf("Lobo del Bosque", 4, "Vive cerca de zonas con arboles.")
        )
    }
}