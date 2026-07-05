package com.farmer.farmermarket.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.farmer.farmermarket.entity.Farmer;
import com.farmer.farmermarket.repository.FarmerRepository;

@Service
public class FarmerService {

    @Autowired
private FarmerRepository farmerRepository;  

    public Farmer saveFarmer(Farmer farmer) {
        return farmerRepository.save(farmer);
    }
    public Farmer login(String email, String password) {
    return farmerRepository.findByEmailAndPassword(email, password);
}
}

