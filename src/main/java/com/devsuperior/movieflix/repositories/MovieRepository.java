package com.devsuperior.movieflix.repositories;


import com.devsuperior.movieflix.entities.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    @Query( value = """
    SELECT m FROM Movie as m
    WHERE m.genre.id = :genreId
    """)
    Page<Movie> searchMovieByGenre(Long genreId, Pageable pageable);
}
