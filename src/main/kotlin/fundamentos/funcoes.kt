package fundamentos

fun main() {
    println(retornaNome())
    dizOi("Daniel", 33)
}

fun retornaNome(): String {
    return "Daniel"
}

fun dizOi(nome: String, idade: Int) {
    println("Oi $nome e sua idade é $idade")
}