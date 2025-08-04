fun ordenarLista(listaOriginal: List<Int>): List<Int> {
    
    val lista = listaOriginal.toMutableList()
    
    val tamanho = lista.size
    for (i in 0 until tamanho - 1) {
        for (j in 0 until tamanho - i - 1) {
            if (lista[j] > lista[j + 1]) {
                // troca os elementos de lugar
                val temp = lista[j]
                lista[j] = lista[j + 1]
                lista[j + 1] = temp
            }
        }
    }
    
    return lista
}

fun main() {
    val lista = listOf(5, 3, 2, 4, 7, 1, 0, 6)
    val ordenada = ordenarLista(lista)
    
    println("Lista original: $lista")
    println("Lista ordenada: $ordenada")
}
