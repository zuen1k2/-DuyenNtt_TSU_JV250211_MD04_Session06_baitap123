package com.example.session06.controller;

import com.example.session06.model.Movie;
import com.example.session06.service.MovieService;
import com.example.session06.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class HomeController {
    @Autowired
    private MovieService movieService;
    @GetMapping("/")
    public String home(Model model){
        List<Movie> movies = movieService.getMovies();
        model.addAttribute("movies", movies);
        return "home";
    }
    @GetMapping("/home")
    public String homePage(Model model) {
        List<Movie> movies = movieService.getMovies();
        model.addAttribute("movies", movies);
        return "home";
    }

    @GetMapping("/detailMovie/{id}")
    public String detailMovie(@PathVariable Long id, Model model){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        Movie movie = movieService.getMovieById(id);
        model.addAttribute("movie", movie);
        model.addAttribute("formater",formatter);
        return "detailMovie";
    }


}
