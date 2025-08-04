package com.tinnova.veiculos.service

import com.tinnova.veiculos.model.Veiculo
import com.tinnova.veiculos.repository.VeiculoRepository
import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*
import org.mockito.Mockito.*
import java.util.*

class VeiculoServiceTest {

    private lateinit var repository: VeiculoRepository
    private lateinit var service: VeiculoService

    @BeforeEach
    fun setup() {
        repository = mock(VeiculoRepository::class.java)
        service = VeiculoService(repository)
    }

    @Test
    fun `deve criar veiculo com marca válida`() {
        val veiculo = Veiculo(veiculo = "Civic", marca = "Honda", ano = 2020, descricao = "Teste")
        `when`(repository.save(any(Veiculo::class.java))).thenReturn(veiculo)

        val salvo = service.criar(veiculo)

        assertEquals("Honda", salvo.marca)
        verify(repository).save(any(Veiculo::class.java))
    }

    @Test
    fun `deve lançar excecao ao criar veiculo com marca inválida`() {
        val veiculo = Veiculo(veiculo = "Fake", marca = "Zz", ano = 2022, descricao = "Teste inválido")

        val exception = assertThrows<IllegalArgumentException> {
            service.criar(veiculo)
        }

        assertTrue(exception.message!!.contains("não é permitida"))
    }

    @Test
    fun `deve retornar veiculo ao buscar por id`() {
        val veiculo = Veiculo(id = 1, veiculo = "Onix", marca = "Chevrolet", ano = 2019, descricao = "Desc")
        `when`(repository.findById(1)).thenReturn(Optional.of(veiculo))

        val encontrado = service.buscarPorId(1)

        assertEquals(1, encontrado.id)
        assertEquals("Onix", encontrado.veiculo)
    }

    @Test
    fun `deve lançar excecao ao buscar por id inexistente`() {
        `when`(repository.findById(99)).thenReturn(Optional.empty())

        val exception = assertThrows<NoSuchElementException> {
            service.buscarPorId(99)
        }

        assertEquals("Veículo com ID 99 não encontrado.", exception.message)
    }

    @Test
    fun `deve deletar veiculo existente`() {
        `when`(repository.existsById(1)).thenReturn(true)

        service.deletar(1)

        verify(repository).deleteById(1)
    }

    @Test
    fun `deve lançar excecao ao deletar veiculo inexistente`() {
        `when`(repository.existsById(99)).thenReturn(false)

        val exception = assertThrows<NoSuchElementException> {
            service.deletar(99)
        }

        assertEquals("Veículo com ID 99 não encontrado.", exception.message)
    }
}
