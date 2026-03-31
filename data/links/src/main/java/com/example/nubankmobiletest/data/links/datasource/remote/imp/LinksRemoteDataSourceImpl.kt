package com.example.nubankmobiletest.data.links.datasource.remote.imp

import com.example.nubankmobiletest.data.links.datasource.remote.api.ILinksApi
import com.example.nubankmobiletest.data.links.datasource.remote.api.ILinksRemoteDataSource
import com.example.nubankmobiletest.data.links.model.LinkApiModel

class LinksRemoteDataSourceImpl(
    private val linksApi: ILinksApi
) : ILinksRemoteDataSource {

    override suspend fun shorten(originalUrl: String): LinkApiModel {
        return linksApi.shortenAnLink(originalUrl)
    }
}