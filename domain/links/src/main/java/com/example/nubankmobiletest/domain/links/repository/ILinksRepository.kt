package com.example.nubankmobiletest.domain.links.repository

import com.example.nubankmobiletest.domain.links.model.LinkModel

interface ILinksRepository {

    suspend fun shortenAnLink(originalUrl: String): LinkModel

}