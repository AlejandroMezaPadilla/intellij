fun main() {
    println(mayorDeTres(5, 10, 3))

    calcularDescuento(150.0, false)

    println(convertirNota(65.3, "Física"))

}
fun mayorDeTres(a: Int, b: Int, c: Int): String {

    // aqui estamos haciendo que sean iguales
    if (a == b && b == c) {
        return "Los tres números son iguales: $a"
    }
    //  a es el mayor
    if (a > b && a > c) {
        return "El mayor es $a"
    }
    //  b es el mayor
    if (b > a && b >c) {
        return "El mayor es $b"
    }
    //  c es el mayor
    if (c>a && c>b) {
        return "El mayor es $c"
    }
    //  empates
    if (a==b && a>c) {
        return "Empate entre $a y $b"
    }
    if (a==c && a>b) {
        return "Empate entre $a y $c"
    }
    if (b==c && b > a) {
        return "Empate entre $b y $c"
    }
    return "Error perro "
}

// ejerc2

fun calcularDescuento(montoTotal: Double, esClienteFrecuente: Boolean): String {
    var descuento = 0.0
    if (esClienteFrecuente) {
        if (montoTotal >= 500) {
            descuento = 25.0
        } else if (montoTotal >= 200) {
            descuento = 15.0
        } else if (montoTotal >= 50) {
            descuento = 10.0
        } else {
            descuento = 5.0
        }
    } else {
        if (montoTotal >= 500) {
            descuento = 15.0
        } else if (montoTotal >= 200) {
            descuento = 10.0
        } else {
            descuento = 0.0
        }
    }
    val montoDescuento = montoTotal * (descuento / 100)
    val totalPagar = montoTotal - montoDescuento
    return "Monto original: $${"%.2f".format(montoTotal)} | Descuento: ${descuento.toInt()}% | Total a pagar: $${"%.2f".format(totalPagar)}"
}

//ejercicio 3
fun convertirNota(nota: Double, curso: String): String {
    if (nota < 0 || nota > 100) {
        return "Error: nota inválida ($nota). Debe estar entre 0 y 100."
    }
    var letra = ""
    var descripcion = ""
    if (nota >= 90) {
        letra = "A"
        descripcion = "Excelente"
    } else if (nota >= 80) {
        letra = "B"
        descripcion = "Notable"
    } else if (nota >= 70) {
        letra = "C"
        descripcion = "Aprobado"
    } else if (nota >= 60) {
        letra = "D"
        descripcion = "Aprobado mínimo"
    } else {
        letra = "F"
        descripcion = "Reprobado"
    }
    return "Curso: $curso | Nota: $nota → $letra ($descripcion)"
}
