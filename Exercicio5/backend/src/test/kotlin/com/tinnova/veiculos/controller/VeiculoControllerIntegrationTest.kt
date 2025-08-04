package com.tinnova.veiculos.controller

import com.tinnova.veiculos.model.Veiculo
import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.web.client.TestRestTemplate
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.http.*

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(OrderAnnotation::class)
class VeiculoControllerIntegrationTest {

    @LocalServerPort
    private var port: Int = 0

    @Autowired
    private lateinit var restTemplate: TestRestTemplate

    private fun getBaseUrl() = "http://localhost:$port/veiculos"

    companion object {
        var veiculoId: Long? = null
    }

    @Test @Order(1)
    fun `deve criar um novo veiculo`() {
        val novo = Veiculo(
            veiculo = "Prisma",
            marca = "Chevrolet",
            ano = 2018,
            descricao = "Novo",
            vendido = false
        )

        val response = restTemplate.postForEntity(getBaseUrl(), novo, Veiculo::class.java)
        assertEquals(HttpStatus.OK, response.statusCode)
        assertNotNull(response.body?.id)
        veiculoId = response.body!!.id
    }

    @Test @Order(2)
    fun `deve listar todos os veiculos`() {
        val response = restTemplate.getForEntity(getBaseUrl(), Array<Veiculo>::class.java)
        assertEquals(HttpStatus.OK, response.statusCode)
        assertTrue(response.body!!.isNotEmpty())
    }

    @Test @Order(3)
    fun `deve buscar veiculo por id`() {
        assertNotNull(veiculoId)
        val response = restTemplate.getForEntity("${getBaseUrl()}/${veiculoId!!}", Veiculo::class.java)
        assertEquals(HttpStatus.OK, response.statusCode)
        assertEquals("Prisma", response.body?.veiculo)
    }

    @Test @Order(4)
    fun `deve atualizar veiculo com PUT`() {
        val atualizado = Veiculo(
            id = veiculoId,
            veiculo = "Prisma LT",
            marca = "Chevrolet",
            ano = 2018,
            descricao = "Atualizado",
            vendido = true
        )

        val headers = HttpHeaders().apply { contentType = MediaType.APPLICATION_JSON }
        val entity = HttpEntity(atualizado, headers)

        val response = restTemplate.exchange("${getBaseUrl()}/${veiculoId!!}", HttpMethod.PUT, entity, Veiculo::class.java)
        assertEquals(HttpStatus.OK, response.statusCode)
        assertEquals("Prisma LT", response.body?.veiculo)
    }

    @Test @Order(5)
    fun `deve atualizar apenas campo vendido com PATCH`() {
        val patch = mapOf("vendido" to false)
        val headers = HttpHeaders().apply { contentType = MediaType.APPLICATION_JSON }
        val entity = HttpEntity(patch, headers)

        val response = restTemplate.exchange("${getBaseUrl()}/${veiculoId!!}", HttpMethod.PATCH, entity, Veiculo::class.java)
        assertEquals(HttpStatus.OK, response.statusCode)
        assertFalse(response.body!!.vendido)
    }

    @Test @Order(6)
    fun `deve deletar veiculo`() {
        val response = restTemplate.exchange("${getBaseUrl()}/${veiculoId!!}", HttpMethod.DELETE, null, Void::class.java)
        assertTrue(
            response.statusCode == HttpStatus.OK || response.statusCode == HttpStatus.NO_CONTENT,
            "Esperado 200 OK ou 204 No Content, mas foi ${response.statusCode}"
        )
    }
}
