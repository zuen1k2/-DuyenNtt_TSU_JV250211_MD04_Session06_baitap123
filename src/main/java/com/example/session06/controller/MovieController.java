package com.example.session06.controller;

import com.example.session06.UserSession;
import com.example.session06.model.Customer;
import com.example.session06.model.Movie;
import com.example.session06.model.ROLE;
import com.example.session06.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping
    public String listMovies(Model model, RedirectAttributes redirectAttributes) {
        Customer customer = UserSession.customer;
        if (customer == null || customer.getRole() != ROLE.USER) {
            redirectAttributes.addFlashAttribute("message","Bạn cần phải đăng nhập bằng USER");
            return "redirect:/login";
        }
     model.addAttribute("movies",movieService.getMovies());
        return "listMovie";
    }
    @GetMapping("/add")
    public String showAddMovieForm(Model model, RedirectAttributes redirectAttributes) {
        Customer customer = UserSession.customer;
        if (customer == null || customer.getRole() != ROLE.USER) {
            redirectAttributes.addFlashAttribute("message", "Bạn cần phải đăng nhập trước");
            return "redirect:/login";
        }
        model.addAttribute("movie", new Movie());
        return "formAddMovie";
    }
    @PostMapping("/add")
    public String addMovie(@ModelAttribute Movie movie, Model model,  RedirectAttributes redirectAttributes) {
        Customer customer = UserSession.customer;
        if (customer == null || customer.getRole() != ROLE.USER) {
            redirectAttributes.addFlashAttribute("message","Bạn cần phải đăng nhập trước.");
            return "redirect:/login";
        }
        if (movie.getTitle() == null || movie.getTitle().isEmpty()) {
            model.addAttribute("error","Tiêu đề không được để trống.");
            return "formAddMovie";
        }
        movieService.addMovie(movie);
        redirectAttributes.addFlashAttribute("message","Thêm mới phim thành công.");
        return "redirect:/movies";
    }
    @GetMapping("/edit/{id}")
    public String showEditMovieForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Customer customer = UserSession.customer;
        if (customer == null || customer.getRole() != ROLE.USER) {
            redirectAttributes.addFlashAttribute("message", "Bạn cần phải đăng nhập trước");
            return "redirect:/login";
        }
        Movie movie = movieService.getMovieById(id);
        if (movie == null) {
            redirectAttributes.addFlashAttribute("message", "Phim không tồn tại!");
            return "redirect:/movies";
        }
        model.addAttribute("movie", movie);
        return "formUpdateMovie";
    }
        @PostMapping("/edit/{id}")
        public String updateMovie(@PathVariable Long id,
                @ModelAttribute Movie movie,
                RedirectAttributes redirectAttributes) {
            Customer customer = UserSession.customer;
            if (customer == null || customer.getRole() != ROLE.USER) {
                redirectAttributes.addFlashAttribute("message","Bạn cần phải đăng nhập trước");
                return "redirect:/login";
            }

            movie.setId(id); // gắn lại id
            movieService.updateMovie(movie);
            redirectAttributes.addFlashAttribute("message","Sửa phim thành công!");
            return "redirect:/movies";
        }

    @GetMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id,Model model, RedirectAttributes redirectAttributes) {
        Customer customer = UserSession.customer;
        if (customer == null || customer.getRole() != ROLE.USER) {
            redirectAttributes.addFlashAttribute("message", "Bạn cần phải đăng nhập trước nhé !");
            return "redirect:/login";
        }
        movieService.deleteMovie(id);
        return "redirect:/movies";
    }
    }



