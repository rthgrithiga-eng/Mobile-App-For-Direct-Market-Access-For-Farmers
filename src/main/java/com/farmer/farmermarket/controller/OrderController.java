package com.farmer.farmermarket.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.farmer.farmermarket.entity.OrderDetails;
import com.farmer.farmermarket.service.OrderService;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @GetMapping("/buy")
    public String buyProduct(Model model) {
        model.addAttribute("order", new OrderDetails());
        return "buy-product";


    }

    @PostMapping("/buy")
public String saveOrder(OrderDetails order) {

    orderService.saveOrder(order);

    return "order-success";
   }
   @GetMapping("/orders")
public String viewOrders(Model model) {

    model.addAttribute("orders", orderService.getAllOrders());

    return "orders";
}
}
