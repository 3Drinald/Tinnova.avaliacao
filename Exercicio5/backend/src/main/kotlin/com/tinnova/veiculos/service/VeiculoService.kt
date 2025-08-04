package com.tinnova.veiculos.service

import com.tinnova.veiculos.model.Veiculo
import com.tinnova.veiculos.repository.VeiculoRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class VeiculoService(private val repository: VeiculoRepository) {

    private val MARCAS_VALIDAS = setOf(
        "Toyota", "Ford", "Honda", "Chevrolet", "Volkswagen", "Fiat", "Hyundai", "Renault"
    )

    fun listarTodos(): List<Veiculo> = repository.findAll()

    fun buscarPorId(id: Long): Veiculo = repository.findById(id).orElseThrow {
        NoSuchElementException("Veículo com ID $id não encontrado.")
    }

    fun criar(veiculo: Veiculo): Veiculo {
        if (!MARCAS_VALIDAS.contains(veiculo.marca)) {
            throw IllegalArgumentException("Marca '${veiculo.marca}' não é permitida.")
        }

        return repository.save(
            veiculo.copy(
                created = LocalDateTime.now(),
                updated = LocalDateTime.now()
            )
        )
    }

    fun atualizar(id: Long, novoVeiculo: Veiculo): Veiculo {
        if (!MARCAS_VALIDAS.contains(novoVeiculo.marca)) {
            throw IllegalArgumentException("Marca '${novoVeiculo.marca}' não é permitida.")
        }

        val existente = buscarPorId(id)
        val atualizado = existente.copy(
            veiculo = novoVeiculo.veiculo,
            marca = novoVeiculo.marca,
            ano = novoVeiculo.ano,
            descricao = novoVeiculo.descricao,
            vendido = novoVeiculo.vendido,
            updated = LocalDateTime.now()
        )
        return repository.save(atualizado)
    }

    fun atualizarParcial(id: Long, patch: Map<String, Any>): Veiculo {
        val veiculo = buscarPorId(id)

        patch["veiculo"]?.let {
            if (it is String) veiculo.veiculo = it
        }

        patch["vendido"]?.let {
            if (it is Boolean) veiculo.vendido = it
        }

        veiculo.updated = LocalDateTime.now()
        return repository.save(veiculo)
    }

    fun deletar(id: Long) {
        if (!repository.existsById(id)) {
            throw NoSuchElementException("Veículo com ID $id não encontrado.")
        }
        repository.deleteById(id)
    }

    

    fun buscarNaoVendidos(): List<Veiculo> =
        repository.findAll().filter { !it.vendido }

    fun agruparPorMarca(): Map<String, Long> =
        repository.findAll()
            .groupingBy { it.marca }
            .eachCount()
            .mapValues { it.value.toLong() }

    fun agruparPorDecada(): Map<String, Long> =
        repository.findAll()
            .groupingBy { "${(it.ano / 10) * 10}s" }
            .eachCount()
            .mapValues { it.value.toLong() }

    fun buscarCriadosUltimaSemana(): List<Veiculo> {
        val umaSemanaAtras = LocalDateTime.now().minusDays(7)
        return repository.findAll().filter { it.created.isAfter(umaSemanaAtras) }
    }
}
