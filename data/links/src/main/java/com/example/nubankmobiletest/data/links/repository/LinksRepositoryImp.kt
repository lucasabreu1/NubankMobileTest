package com.example.nubankmobiletest.data.links.repository

import com.example.nubankmobiletest.data.links.datasource.remote.api.ILinksRemoteDataSource
import com.example.nubankmobiletest.data.links.model.ToLinkModel
import com.example.nubankmobiletest.domain.links.model.LinkModel
import com.example.nubankmobiletest.domain.links.repository.ILinksRepository

class LinksRepositoryImp (
    private val remoteDataSource: ILinksRemoteDataSource
) : ILinksRepository {
    
    override suspend fun shortenAnLink(originalUrl: String): LinkModel {

        val linkModel = remoteDataSource.shorten(originalUrl).ToLinkModel()

        return linkModel
    }

}