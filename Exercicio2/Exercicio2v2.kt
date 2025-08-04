fun ordenarListaComLog(listaOriginal: List<Int>): List<Int> {
    val lista = listaOriginal.toMutableList()
    val tamanho = lista.size

    println("Estado inicial: $lista\n")

    for (i in 0 until tamanho - 1) {
        println("Iteração $i:")
        for (j in 0 until tamanho - i - 1) {
            if (lista[j] > lista[j + 1]) {
                val temp = lista[j]
                lista[j] = lista[j + 1]
                lista[j + 1] = temp
            }
            println("  Após comparar índices $j e ${j + 1}: $lista")
        }
        println("=> Após a iteração $i: $lista\n")
    }

    return lista
}

fun main() {
    val lista = listOf(5, 3, 2, 4, 7, 1, 0, 6)
    val ordenada = ordenarListaComLog(lista)

    println("Lista final ordenada: $ordenada")
}
