package com.tinnova.veiculos.repository

import com.tinnova.veiculos.model.Veiculo
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface VeiculoRepository : JpaRepository<Veiculo, Long> {
    fun findByMarca(marca: String): List<Veiculo>
    fun findByAno(ano: Int): List<Veiculo>
    fun findByMarcaAndAnoAndVeiculo(marca: String, ano: Int, veiculo: String): List<Veiculo>
}
