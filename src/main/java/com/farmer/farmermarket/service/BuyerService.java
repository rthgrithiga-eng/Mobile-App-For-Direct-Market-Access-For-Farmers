package com.farmer.farmermarket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farmer.farmermarket.entity.Buyer;
import com.farmer.farmermarket.entity.Product;
import com.farmer.farmermarket.repository.BuyerRepository;

@Service
public class BuyerService {

    @Autowired
    private BuyerRepository buyerRepository;

    public Buyer saveBuyer(Buyer buyer) {
        return buyerRepository.save(buyer);
    }

    public Buyer login(String email, String password) {
        return buyerRepository.findByEmailAndPassword(email, password);
    }
    


}