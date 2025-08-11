package com.example.cleanmovieapp.data.repository

import com.example.cleanmovieapp.data.remote.MovieAPI
import com.example.cleanmovieapp.data.remote.dto.MovieDetailDTO
import com.example.cleanmovieapp.data.remote.dto.MoviesDTO
import com.example.cleanmovieapp.domain.repository.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(private val api: MovieAPI) : MovieRepository {
    override suspend fun getMovies(search: String): MoviesDTO {
        return api.getMovies(searchString = search)

    }

    override suspend fun getMovieDetail(imdbId: String): MovieDetailDTO {
        return api.getMovieDetail(imdbId = imdbId)

    }
}