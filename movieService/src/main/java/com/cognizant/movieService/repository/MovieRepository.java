package com.cognizant.movieService.repository;

import com.cognizant.movieService.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
    List<Movie> findByTitle(String title);
    List<Movie> findByGenre_GenreName(String genreName);
    List<Movie> findByDirector(String director);
}