class Votacao(
    private val totalEleitores: Int,
    private val votosValidos: Int,
    private val votosBrancos: Int,
    private val votosNulos: Int
) {
    fun percentualValidos(): Double {
        return (votosValidos.toDouble() / totalEleitores) * 100
    }

    fun percentualBrancos(): Double {
        return (votosBrancos.toDouble() / totalEleitores) * 100
    }

    fun percentualNulos(): Double {
        return (votosNulos.toDouble() / totalEleitores) * 100
    }
}

fun main() {
    val votacao = Votacao(
        totalEleitores = 1000,
        votosValidos = 800,
        votosBrancos = 150,
        votosNulos = 50
    )

    println("Percentual de votos válidos: ${"%.2f".format(votacao.percentualValidos())}%")
    println("Percentual de votos brancos: ${"%.2f".format(votacao.percentualBrancos())}%")
    println("Percentual de votos nulos: ${"%.2f".format(votacao.percentualNulos())}%")
}
