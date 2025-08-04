fun somaMultiplosDe3ou5(x: Int): Int {
    var soma = 0
    for (i in 1 until x) {
        if (i % 3 == 0 || i % 5 == 0) {
            soma += i
        }
    }
    return soma
}

fun main() {
    val numero = 10

    val resultado = somaMultiplosDe3ou5(numero)
    println("Soma dos múltiplos de 3 ou 5 abaixo de $numero: $resultado")
}
