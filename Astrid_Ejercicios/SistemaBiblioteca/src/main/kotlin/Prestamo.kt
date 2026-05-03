package org.example

class Prestamo(){
    val diasPretamo = 15
    var diasRetrazo : Int = 0

    fun prestar(
        libro: Litro,
        estudiante: Estudiante,
    ): Prestamo {

        if (libro.EstadoDeDisponibilidad == true) {

            libro.EstadoDeDisponibilidad = false

            if ( diasPretamo > 15) {
                diasRetrazo = 0 +

            }



        }



        return

    }
}
