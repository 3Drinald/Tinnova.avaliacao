package com.tinnova.veiculos.controller

import com.tinnova.veiculos.model.Veiculo
import org.junit.jupiter.api.*
import org.junit.jupiter.api.Assertions.*
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.web.client.TestRestTemplate
import org.springframework.boot.test.web.server.LocalServerPort
import org.springframework.http.HttpStatus
import java.time.LocalDateTime

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class VeiculoFiltroIntegrationTest {

    @LocalServerPort
    private var port: Int = 0

    @Autowired
    private lateinit var restTemplate: TestRestTemplate

    private fun getUrl(endpoint: String) = "http://localhost:$port$endpoint"

    @BeforeEach
    fun popularBanco() {
        restTemplate.postForEntity(getUrl("/veiculos/popular"), null, String::class.java)
    }

    @Test
    fun `deve agrupar veiculos por marca`() {
        val response = restTemplate.getForEntity(getUrl("/veiculos/por-marca"), Map::class.java)
        assertEquals(HttpStatus.OK, response.statusCode)

        val marcas = response.body as Map<*, *>
        assertTrue(marcas.containsKey("Chevrolet") || marcas.isNotEmpty())
    }

    @Test
    fun `deve agrupar veiculos por decada`() {
        val response = restTemplate.getForEntity(getUrl("/veiculos/por-decada"), Map::class.java)
        assertEquals(HttpStatus.OK, response.statusCode)

        val decadas = response.body as Map<*, *>
        assertTrue(decadas.isNotEmpty(), "Nenhuma década encontrada.")
    }

    @Test
    fun `deve listar veiculos criados na ultima semana`() {
        val response = restTemplate.getForEntity(getUrl("/veiculos/ultima-semana"), Array<Veiculo>::class.java)
        assertEquals(HttpStatus.OK, response.statusCode)

        val lista = response.body!!
        if (lista.isNotEmpty()) {
            val seteDiasAtras = LocalDateTime.now().minusDays(7)
            lista.forEach {
                assertTrue(it.created.isAfter(seteDiasAtras), "Veículo fora do período: ${it.created}")
            }
        }
    }
}
