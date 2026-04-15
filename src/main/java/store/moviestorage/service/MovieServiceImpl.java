package store.moviestorage.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import store.moviestorage.converter.MovieConverter;
import store.moviestorage.dto.MovieDto;
import store.moviestorage.entity.MovieEntity;
import store.moviestorage.repository.MovieRepository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@AllArgsConstructor
@Service
public class MovieServiceImpl implements MovieService {

    private MovieRepository movieRepository;


    @Override
    public boolean isMovieExist(String title) {
        return movieRepository.findByTitle(title).isPresent();
    }

    @Override
    public void addMovie(MovieDto movieDto) {
        movieRepository.save(MovieConverter.toMovieEntity(movieDto));
    }

    @Override
    public void updateMovie(MovieDto movieDto) {
        Optional<MovieEntity> optional = movieRepository.findByTitle(movieDto.getTitle());
        MovieEntity movieEntity = optional.get();
        movieEntity.setTitle(movieDto.getTitle());
        movieEntity.setRating(movieDto.getRating());
        movieEntity.setDescription(movieDto.getDescription());
        movieEntity.setPersonalRating(movieDto.getPersonalRating());
        movieEntity.setReleaseYear(movieDto.getReleaseYear());
        movieEntity.setStatus(movieDto.getStatus());
        movieEntity.setGenre(movieDto.getGenre());
        movieRepository.save(movieEntity);

    }

    @Override
    public void deleteMovie(MovieDto movieDto) {
        movieRepository.delete(movieRepository.findByTitle(movieDto.getTitle()).get());
    }

    @Override
    public MovieDto getMovie(String title) {
        return MovieConverter.toMovieDto(Objects.requireNonNull(movieRepository.findByTitle(title).orElse(null)));
    }

    @Override
    public List<MovieDto> getMovies() {
        return movieRepository.findAll()
                .stream()
                .map(MovieConverter::toMovieDto)
                .toList();
    }
}
