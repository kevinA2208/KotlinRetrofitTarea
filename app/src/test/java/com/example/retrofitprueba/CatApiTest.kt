package com.example.retrofitprueba


import com.example.retrofitprueba.data.network.RetrofitInstance
import kotlinx.coroutines.runBlocking
import org.junit.Test
import strikt.api.expectThat
import strikt.assertions.isNotEmpty
import strikt.assertions.isA
import strikt.assertions.isNotBlank
import strikt.assertions.isNotNull

class CatApiTest {

    @Test
    fun `la API debe devolver al menos un gato con URL válida`() {
        runBlocking {
            // Llamamos a la API real
            val response = RetrofitInstance.api.getRandomCat()

            // Verifica que sea una lista y que no esté vacía
            expectThat(response)
                .isA<List<*>>()
                .isNotEmpty()

            // Verifica que el primer gato tenga una URL no nula y no vacía
            val firstCat = response.firstOrNull()
            expectThat(firstCat?.url)
                .isNotNull()
                .isNotBlank()
        }
    }
}