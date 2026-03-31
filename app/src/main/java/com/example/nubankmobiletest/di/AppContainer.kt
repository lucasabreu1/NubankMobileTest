package com.example.nubankmobiletest.di

import android.content.Context
import com.example.nubankmobiletest.data.links.datasource.remote.retrofit.IRetrofitService
import com.example.nubankmobiletest.data.links.datasource.remote.api.ILinksApi
import com.example.nubankmobiletest.data.links.datasource.remote.api.ILinksRemoteDataSource
import com.example.nubankmobiletest.data.links.datasource.remote.imp.LinksRemoteDataSourceImpl
import com.example.nubankmobiletest.data.links.datasource.remote.retrofit.RetrofitLinksApiImpl
import com.example.nubankmobiletest.data.links.repository.LinksRepositoryImp
import com.example.nubankmobiletest.domain.links.repository.ILinksRepository
import com.example.nubankmobiletest.domain.links.usecase.ShortenLinkUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class AppContainer (context: Context) {

    // --- RETROFIT LIB ---
    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://url-shortener-server.onrender.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val retrofitService by lazy {
        retrofit.create(IRetrofitService::class.java)
    }

     /**
       WITH DEPENDENCY INJECTION ITS EASY TO SWITCH THE HTTP LIB IMPLEMENTATION
       JUST CREATE AND PLUG THE ANOTHER ONE HERE
      **/

    private val linksApi : ILinksApi by lazy {
        RetrofitLinksApiImpl(retrofitService)
    }


    // --- DATA SOURCE ---
    private val linksRemoteDateSource : ILinksRemoteDataSource by lazy {
        LinksRemoteDataSourceImpl(linksApi)
    }


    // --- REPOSITORY ---
    private val linksRepository: ILinksRepository by lazy {
        LinksRepositoryImp(linksRemoteDateSource)
    }


    // --- DOMAIN ---
    val shortenLinkUseCase : ShortenLinkUseCase by lazy {
        ShortenLinkUseCase(linksRepository)
    }
}