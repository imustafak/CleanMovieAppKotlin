package com.example.cleanmovieapp.data.remote

import com.example.cleanmovieapp.data.remote.dto.MovieDetailDTO
import com.example.cleanmovieapp.data.remote.dto.MoviesDTO
import com.example.cleanmovieapp.util.Constants.API_KEY
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieAPI {
    //https://www.omdbapi.com/?apikey=ea5a867e&s=batman
    //https://www.omdbapi.com/?apikey=ea5a867e&i=tt0372784


    @GET(".")
    suspend fun getMovies(
        @Query("s") searchString: String,
        @Query("apikey") apiKey: String = API_KEY
    ) : MoviesDTO
    @GET(".")
    suspend fun getMovieDetail(
        @Query("i") imdbId: String,
        @Query("apikey") apiKey: String = API_KEY
    ) : MovieDetailDTO


}