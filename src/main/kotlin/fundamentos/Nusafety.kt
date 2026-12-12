package fundamentos

fun main() {
    var nome: String? = null
    println(nome?.length)
    println(nome == null)
    var toShort: Short = nome?.length?.toShort() ?: 127
    println(toShort)

    var lista: List<Int?> = listOf(1, 2, null, 4, null, 5)
    var listNullable: List<Int?>? = null
}