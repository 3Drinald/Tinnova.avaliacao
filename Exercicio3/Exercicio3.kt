fun calcularFatorial(n: Int): Long {
    var resultado = 1L
    for (i in 2..n) {
        resultado *= i
    }
    return resultado
}

fun main() {
    val numero = 4 // <- altere este valor para testar diferentes entradas

    if (numero < 0) {
        println("Não é possível calcular o fatorial de um número negativo.")
    } else {
        val fatorial = calcularFatorial(numero)
        println("$numero! = $fatorial")
    }
}

