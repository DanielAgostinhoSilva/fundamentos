package fundamentos

fun main() {
    //print1a10()
    //print10a1()
   // printPar1a10()
    //printRange(1, 10)
   // whileMenorQue10()
    doWhileMenorQue10()
}

fun doWhileMenorQue10() {
    var x = 0
    do {
        println(x)
       x++
    } while(x < 10)
}

fun whileMenorQue10() {
    var x = 1
    while(x <= 10) {
        println(x)
        x++
    }
}

fun print1a10() {
   for(numero in 1..10) {
       println(numero)
   }
}

fun print10a1() {
   for(numero in 10 downTo 1) {
       println(numero)
   }
}

fun printPar1a10() {
    for(numero in 2 .. 10 step 2) {
        println(numero)
    }
}

fun printRange(inicio: Int, fim: Int) {
    for (numero in inicio .. fim) {
        println(numero)
    }
}