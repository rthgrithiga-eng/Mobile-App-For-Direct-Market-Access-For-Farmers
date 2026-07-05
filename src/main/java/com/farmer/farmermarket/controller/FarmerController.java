package com.farmer.farmermarket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.farmer.farmermarket.entity.Farmer;
import com.farmer.farmermarket.service.FarmerService;

@Controller
public class FarmerController {

    @Autowired
    private FarmerService farmerService;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/register")
    public String showRegistration(Model model) {
        model.addAttribute("farmer", new Farmer());
        return "register";
    }

    @PostMapping("/register")
    public String registerFarmer(Farmer farmer) {
        farmerService.saveFarmer(farmer);
        return "redirect:/";
    }
    @GetMapping("/login")
     public String loginPage() {
    return "login";
    
    }
    @PostMapping("/login")
public String loginFarmer(String email, String password) {

    Farmer farmer = farmerService.login(email, password);

    if (farmer != null) {
        return "dashboard";
    } else {
        return "redirect:/login";
    }
    }
    @GetMapping("/dashboard")
public String dashboard() {
    return "dashboard";
    }

   
}