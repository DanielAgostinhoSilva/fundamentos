package fundamentos

fun main() {
    var nome = "Daniel"
    println(nome)
    nome = "Sandra"
    println(nome)
    val nome2 = "Sandra"
    println(nome2)
}

class Variaveis {
    lateinit var nome: String
    fun iniciarVariavel() {
        nome = "Daniel"
    }
}