package com.example.retrofitprueba.data.network
import com.example.retrofitprueba.data.model.CatResponse
import retrofit2.http.GET

interface CatApiService {
    @GET("images/search")
    suspend fun getRandomCat(): List<CatResponse>
}