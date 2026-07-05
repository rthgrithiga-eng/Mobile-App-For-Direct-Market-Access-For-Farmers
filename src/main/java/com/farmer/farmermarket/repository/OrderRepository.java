package com.farmer.farmermarket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.farmer.farmermarket.entity.OrderDetails;

public interface OrderRepository extends JpaRepository<OrderDetails, Long> {

}