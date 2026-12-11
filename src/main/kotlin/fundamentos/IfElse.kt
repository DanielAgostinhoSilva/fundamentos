package fundamentos

fun main() {
    println(parOuImpar(2))
    println(parOuImpar(3))
}

fun parOuImpar(numero: Int): String {
    return if (numero % 2 == 0) {
        "Par"
    } else {
        "Impar"
    }
}