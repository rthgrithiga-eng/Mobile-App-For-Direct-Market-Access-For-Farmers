package com.farmer.farmermarket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.farmer.farmermarket.entity.Buyer;
import com.farmer.farmermarket.entity.Product;

public interface BuyerRepository extends JpaRepository<Buyer, Long> {

    Buyer findByEmailAndPassword(String email, String password);

    

}

