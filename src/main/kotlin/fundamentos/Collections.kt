package fundamentos

import kotlin.collections.sorted

fun main() {
    var lista = listOf(1, 2, 3, 4)
    var pares = lista.filter { it % 2 == 0 }.first()
    println(pares)
    lista.forEach { print("$it,") }
    for (numer in lista) {
        println(numer)
    }
    println(lista[0])
    println(lista.get(1))
    println(lista.size)
    println(lista.indexOf(4))

    var lista2 = mutableListOf<Int?>(1, 2, 3, 14, 5, 0, null)
    println(lista2)
    lista2.add(6)
    lista2.addFirst(0)
    println(lista2)
    lista2.removeAt(0)
    println(lista2)
    lista2.remove(14)
    println(lista2.sortedWith(nullsFirst(naturalOrder())))
    println(lista2.filterNotNull().sorted())

    var setNumeros = mutableSetOf<Int>(1, 2, 3, 4, 5, 6)
    setNumeros.add(1)
    println(setNumeros.contains(5))

    var mapNomesIdade = mutableMapOf<String, Int>("Daniel" to 33, "Gustavo" to 20)
    mapNomesIdade["João"] = 25
    println(mapNomesIdade)
}