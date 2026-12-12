package fundamentos

fun main() {
    val x = 15
    when(x) {
        1, -1 -> println("x é igual a 1")
        2 -> println("x é igual a 2")
        3 -> println("x é igual a 3")
        10 -> {
            println("x é igual a 10")
            println("x é uma dezena")
        }
        in 11..15 -> println("esta entre 11 e 15")
        !in 16..20 -> println("x não está entre 16 e 20")
        else -> println("x não é igual a 1, 2 ou 3")
    }

    println(comecaComOi("oi tudo bem"))
}

fun comecaComOi(x: Any): Boolean {
    return when(x) {
        is String -> x.startsWith("oi")
        else -> false
    }
}