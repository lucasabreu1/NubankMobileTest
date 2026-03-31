package com.example.nubankmobiletest.data.links.datasource.remote.retrofit

import com.example.nubankmobiletest.data.links.model.LinkApiModel
import retrofit2.http.Body
import retrofit2.http.POST

interface IRetrofitService{
    @POST("api/alias")
    suspend fun shortenAnLink(@Body originalUrl: RetrofitLinkRequest) : LinkApiModel
}