package com.example.session06.service;

import com.example.session06.model.Movie;
import com.example.session06.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    private MovieRepository movieRepository;
    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }
    public List<Movie> getMovies() {
        return movieRepository.findAll();
    }
    public void addMovie(Movie movie) {
        movieRepository.save(movie);
    }
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id);
    }
    public void updateMovie(Movie movie) {
        movieRepository.update(movie);
    }
    public void deleteMovie(Long id) {
        movieRepository.delete(id);
    }
}
