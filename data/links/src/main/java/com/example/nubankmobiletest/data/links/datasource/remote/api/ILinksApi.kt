package com.example.nubankmobiletest.data.links.datasource.remote.api

import com.example.nubankmobiletest.data.links.model.LinkApiModel

interface ILinksApi {
    suspend fun shortenAnLink(originalUrl: String): LinkApiModel
}