package com.example.nubankmobiletest.feature.links.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nubankmobiletest.domain.links.model.LinkModel
import com.example.nubankmobiletest.domain.links.model.OperationResult
import com.example.nubankmobiletest.domain.links.usecase.ShortenLinkUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LinksViewModel (
    private val shortenLinkUseCase: ShortenLinkUseCase
) : ViewModel(){

    private val _historyLinks = MutableStateFlow<List<LinkModel>>(emptyList())
    val historyLinks: StateFlow<List<LinkModel>> = _historyLinks.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _errorEvent = MutableSharedFlow<String>()
    val errorEvent = _errorEvent.asSharedFlow()

    fun onShortenClicked(url: String) {
        viewModelScope.launch {

            if (url.isEmpty()){
                _errorEvent.emit("The Link should not be empty")

            }
            else{

                _isLoading.value = true

                val newLinkResult = shortenLinkUseCase(url)

                when(newLinkResult){
                    is OperationResult.Success -> {
                        _historyLinks.value = listOf(newLinkResult.data) + _historyLinks.value
                    }
                    is OperationResult.Error -> {
                        _errorEvent.emit(newLinkResult.message)
                    }
                }

                _isLoading.value = false
            }
        }
    }
}