package store.moviestorage.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import store.moviestorage.entity.MovieEntity;
import store.moviestorage.entity.Status;

import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<MovieEntity, Long> {
    Optional<MovieEntity> findByTitle(String title);

    Page<MovieEntity> findByTitleContainingAndRatingAndPersonalRatingAndReleaseYearAndStatus(String title, Double rating, Double personalRating, Integer releaseYear, Status status, Pageable pageable);

}
