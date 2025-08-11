package com.example.cleanmovieapp.domain.repository

import com.example.cleanmovieapp.data.remote.dto.MovieDetailDTO
import com.example.cleanmovieapp.data.remote.dto.MoviesDTO

interface MovieRepository {
    suspend fun getMovies(search: String): MoviesDTO
    suspend fun getMovieDetail(imdbId: String): MovieDetailDTO



}