package com.example.nubankmobiletest.data.links.datasource.remote.retrofit

import com.example.nubankmobiletest.data.links.datasource.remote.api.ILinksApi
import com.example.nubankmobiletest.data.links.model.LinkApiModel

class RetrofitLinksApiImpl(
    private val service: IRetrofitService
) : ILinksApi {

    override suspend fun shortenAnLink(originalUrl: String): LinkApiModel {

        val retrofitLinkRequest = RetrofitLinkRequest(originalUrl)

        return service.shortenAnLink(retrofitLinkRequest)
    }
}