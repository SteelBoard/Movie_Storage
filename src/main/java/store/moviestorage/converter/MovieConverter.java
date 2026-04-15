package store.moviestorage.converter;

import store.moviestorage.dto.MovieDto;
import store.moviestorage.entity.MovieEntity;

public class MovieConverter {

    public static MovieEntity toMovieEntity(MovieDto movieDto) {
        MovieEntity entity = new MovieEntity();
        entity.setTitle(movieDto.getTitle());
        entity.setDescription(movieDto.getDescription());
        entity.setRating(movieDto.getRating());
        entity.setPersonalRating(movieDto.getPersonalRating());
        entity.setReleaseYear(movieDto.getReleaseYear());
        entity.setStatus(movieDto.getStatus());
        entity.setGenre(movieDto.getGenre());

        return entity;
    }

    public static MovieDto toMovieDto(MovieEntity movieEntity) {
        return new MovieDto(
                movieEntity.getTitle(),
                movieEntity.getDescription(),
                movieEntity.getReleaseYear(),
                movieEntity.getRating(),
                movieEntity.getPersonalRating(),
                movieEntity.getStatus(),
                movieEntity.getGenre()
        );
    }
}
