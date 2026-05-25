package com.aharamOps.aaharaops_backend.repository;

import com.aharamOps.aaharaops_backend.dto.RestaurantRequest;
import com.aharamOps.aaharaops_backend.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    
}
