package com.farmer.farmermarket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farmer.farmermarket.entity.OrderDetails;
import com.farmer.farmermarket.repository.OrderRepository;
import java.util.List;
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    public OrderDetails saveOrder(OrderDetails order) {
        return orderRepository.save(order);
    }



public List<OrderDetails> getAllOrders() {
    return orderRepository.findAll();
}
}
