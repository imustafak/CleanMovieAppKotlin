package com.example.cleanmovieapp.domain.use_case.get_movies
import android.net.http.HttpException
import com.example.cleanmovieapp.data.remote.dto.toMovieList
import com.example.cleanmovieapp.domain.model.Movie
import com.example.cleanmovieapp.domain.repository.MovieRepository
import com.example.cleanmovieapp.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOError
import javax.inject.Inject

class GetMovieUseCase @Inject constructor(private val repository: MovieRepository)  {
    fun executeGetMovies(search : String) : Flow<Resource<List<Movie>>> = flow{
        try {
            emit(Resource.Loading())
            val movieList = repository.getMovies(search)
            if (movieList.Response.equals("True")){
                emit(Resource.Success(movieList.toMovieList()))
            }
            else {
                emit(Resource.Error("Movie not found"))
            }

        }
        catch (e : IOError){
            emit(Resource.Error("No internet connection"))


        }
        catch (e : retrofit2.HttpException)
        {
            emit(Resource.Error(e.localizedMessage ?: "Error"))

        }



    }

}