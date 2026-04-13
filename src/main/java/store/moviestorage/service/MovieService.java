package store.moviestorage.service;

import store.moviestorage.dto.MovieDto;

import java.util.List;

public interface MovieService {
    boolean isMovieExist(String title);
    void addMovie(MovieDto movieDto);
    void updateMovie(MovieDto movieDto);
    void deleteMovie(MovieDto movieDto);
    MovieDto getMovie(String title);
    List<MovieDto> getMovies();
}
