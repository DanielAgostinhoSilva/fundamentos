package fundamentos

class Carro(val cor: String, val anoFabricacao: Int, val dono: Dono) {
}

data class Dono(var nome: String, var idade: Int)

fun main() {
    var carro = Carro("Azul", 2020, Dono("Daniel", 33))
    println(carro.cor)
    println(carro.dono)
}