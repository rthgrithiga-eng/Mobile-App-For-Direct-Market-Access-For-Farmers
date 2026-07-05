package com.farmer.farmermarket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.farmer.farmermarket.entity.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

}