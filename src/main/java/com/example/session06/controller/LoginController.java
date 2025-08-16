package com.example.session06.controller;

import com.example.session06.UserSession;
import com.example.session06.model.Customer;
import com.example.session06.model.ROLE;
import com.example.session06.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller

public class LoginController {
    @Autowired
    private UserService userService;
    @GetMapping("/login")
    public String login(Model model){
        return "login";
    }
    @PostMapping("/login")
    public String processLogin( String username, String password, Model model, RedirectAttributes redirectAttributes ){
        Customer customer = userService.login(username,password);
        if(customer != null){
            UserSession.customer = customer;
            redirectAttributes.addFlashAttribute("message","Login Success");
            if (customer.getRole() == ROLE.USER) {
                return "redirect:/movies";
            } else if (customer.getRole() == ROLE.ADMIN) {
                return "redirect:/admin";
            }
        }
        model.addAttribute("error","Invalid username or password");
        return "login";
    }

}
