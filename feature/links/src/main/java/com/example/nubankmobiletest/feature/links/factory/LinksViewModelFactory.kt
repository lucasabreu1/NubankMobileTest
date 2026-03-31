package com.example.nubankmobiletest.feature.links.factory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.nubankmobiletest.domain.links.usecase.ShortenLinkUseCase
import com.example.nubankmobiletest.feature.links.viewmodel.LinksViewModel

class LinksViewModelFactory(
    private val shortenLinkUseCase: ShortenLinkUseCase
) : ViewModelProvider.Factory {


    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LinksViewModel::class.java)) {
            return LinksViewModel(shortenLinkUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}