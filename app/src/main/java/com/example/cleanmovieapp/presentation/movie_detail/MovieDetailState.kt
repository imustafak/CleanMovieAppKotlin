package com.example.cleanmovieapp.presentation.movie_detail

import com.example.cleanmovieapp.domain.model.MovieDetail

data class MovieDetailState(
    val isLoading: Boolean = false,
    val movie: MovieDetail? = null,
    val error: String = ""
)