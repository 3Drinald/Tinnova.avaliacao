package com.tinnova.veiculos.model

import jakarta.persistence.*
import java.time.LocalDateTime

@Entity
data class Veiculo(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var veiculo: String = "",
    var marca: String = "",
    var ano: Int = 0,
    var descricao: String = "",
    var vendido: Boolean = false,

    var created: LocalDateTime = LocalDateTime.now(),
    var updated: LocalDateTime = LocalDateTime.now()
)
