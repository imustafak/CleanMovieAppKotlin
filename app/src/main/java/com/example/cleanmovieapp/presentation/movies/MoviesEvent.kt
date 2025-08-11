package com.example.cleanmovieapp.presentation.movies

sealed class MoviesEvent {
    data class Search(val searchString: String) : MoviesEvent()
    data class Error(val errorMessage: String) : MoviesEvent()
    object Loading : MoviesEvent()

}