package com.tinnova.veiculos.controller

import com.tinnova.veiculos.model.Veiculo
import com.tinnova.veiculos.service.VeiculoService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/veiculos")
class VeiculoController(private val service: VeiculoService) {

    @GetMapping
    fun listar(): ResponseEntity<List<Veiculo>> =
        ResponseEntity.ok(service.listarTodos())

    @GetMapping("/{id}")
    fun buscar(@PathVariable id: Long): ResponseEntity<Veiculo> =
        ResponseEntity.ok(service.buscarPorId(id))

    @PostMapping
    fun criar(@RequestBody veiculo: Veiculo): ResponseEntity<Veiculo> =
        ResponseEntity.ok(service.criar(veiculo))

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: Long, @RequestBody veiculo: Veiculo): ResponseEntity<Veiculo> =
        ResponseEntity.ok(service.atualizar(id, veiculo))

    @PatchMapping("/{id}")
    fun patch(@PathVariable id: Long, @RequestBody patch: Map<String, Any>): ResponseEntity<Veiculo> =
        ResponseEntity.ok(service.atualizarParcial(id, patch))

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        service.deletar(id)
        return ResponseEntity.noContent().build()
    }


    @GetMapping("/nao-vendidos")
    fun listarNaoVendidos(): List<Veiculo> = service.buscarNaoVendidos()

    @GetMapping("/por-marca")
    fun agruparPorMarca(): Map<String, Long> = service.agruparPorMarca()

    @GetMapping("/por-decada")
    fun agruparPorDecada(): Map<String, Long> = service.agruparPorDecada()

    @GetMapping("/ultima-semana")
    fun listarCriadosUltimaSemana(): List<Veiculo> = service.buscarCriadosUltimaSemana()

    @PostMapping("/popular")
fun popularComDadosDeTeste(): String {
    val lista = listOf(
        Veiculo(veiculo = "Civic", marca = "Honda", ano = 2015, descricao = "Automatico"),
        Veiculo(veiculo = "Corolla", marca = "Toyota", ano = 2010, descricao = "Conservado", vendido = true),
        Veiculo(veiculo = "Gol", marca = "Volkswagen", ano = 1999, descricao = "Popular"),
        Veiculo(veiculo = "Uno", marca = "Fiat", ano = 2003, descricao = "Compacto"),
        Veiculo(veiculo = "HB20", marca = "Hyundai", ano = 2020, descricao = "Novo", vendido = true),
        Veiculo(veiculo = "Ka", marca = "Ford", ano = 2012, descricao = "Economico"),
        Veiculo(veiculo = "Onix", marca = "Chevrolet", ano = 2018, descricao = "Flex"),
        Veiculo(veiculo = "Logan", marca = "Renault", ano = 2016, descricao = "Sedan confortavel", vendido = true),
        Veiculo(veiculo = "Fit", marca = "Honda", ano = 2009, descricao = "Compacto e versatil"),
        Veiculo(veiculo = "Fusion", marca = "Ford", ano = 2011, descricao = "Luxo")
    )
    lista.forEach { service.criar(it) }
    return "Banco populado com ${lista.size} veículos"
}
}
