package com.farmer.farmermarket.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.farmer.farmermarket.entity.Farmer;

public interface FarmerRepository extends JpaRepository<Farmer, Long> {
    Farmer findByEmailAndPassword(String email, String password);

}
