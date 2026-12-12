package fundamentos

class MinhaClasse(
    var nome: String,
    var endereco: String,
    var idade: Int
) {
    var cidade: String = ""
    companion object {
        fun criaClasse(): MinhaClasse {
           return MinhaClasse("Daniel", "Rua Teste", 24)
        }
    }
}

class SegundaClasse(
    var nome: String,
    var endereco: String,
    var idade: Int
){
    fun criaClasse(): SegundaClasse {
        return SegundaClasse("Daniel", "Rua Teste", 24)
    }
}

fun main() {
    //var segundaClasse = SegundaClasse().criaClasse()
    var minhaClasse = MinhaClasse.criaClasse()
}