package com.example.nubankmobiletest.domain.links.usecase

import com.example.nubankmobiletest.domain.links.model.LinkModel
import com.example.nubankmobiletest.domain.links.model.OperationResult
import com.example.nubankmobiletest.domain.links.repository.ILinksRepository

class ShortenLinkUseCase (
    private val repository: ILinksRepository
) {
    suspend operator fun invoke(originalUrl: String) : OperationResult<LinkModel> {

        return try {
            val result = repository.shortenAnLink(originalUrl)
            OperationResult.Success(result)

        } catch (e: Exception) {
            OperationResult.Error(e.message ?: "URL shortening service unavailable !\n Try again!")
        }
    }
}