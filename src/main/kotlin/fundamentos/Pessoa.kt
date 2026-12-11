package fundamentos

class Pessoa(var name: String, var idade: Int) {
    override fun toString(): String {
        return "Classe: Pessoa. Nome: $name, Idade: $idade"
    }
}

fun main() {
    var daniel = Pessoa("Daniel", 33)
    println(daniel)
}