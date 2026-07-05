package com.farmer.farmermarket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.farmer.farmermarket.entity.Buyer;
import com.farmer.farmermarket.entity.Product;
import com.farmer.farmermarket.service.BuyerService;

@Controller
public class BuyerController {

    @Autowired
    private BuyerService buyerService;

    @GetMapping("/buyer-register")
    public String showRegister(Model model) {
        model.addAttribute("buyer", new Buyer());
        return "buyer-register";
    }

    @PostMapping("/buyer-register")
    public String registerBuyer(Buyer buyer) {
        buyerService.saveBuyer(buyer);
        return "redirect:/buyer-login";
    }

    @GetMapping("/buyer-login")
    public String loginPage() {
        return "buyer-login";
    }

    @PostMapping("/buyer-login")
    public String loginBuyer(String email, String password) {

        Buyer buyer = buyerService.login(email, password);

        if (buyer != null) {
            return "buyer-dashboard";
        } else {
            return "redirect:/buyer-login";
        }
    }
    @GetMapping("/buyer-dashboard")
public String buyerDashboard() {
    return "buyer-dashboard";
    }
    
}
