package com.example.nubankmobiletest.data.links.datasource.remote.api

import com.example.nubankmobiletest.data.links.model.LinkApiModel

interface ILinksRemoteDataSource {
    suspend fun shorten(originalUrl: String): LinkApiModel
}