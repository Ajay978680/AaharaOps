package com.aharamOps.aaharaops_backend.services;

import com.aharamOps.aaharaops_backend.dto.RestaurantRequest;
import com.aharamOps.aaharaops_backend.repository.RestaurantRepository;
import com.aharamOps.aaharaops_backend.entity.Restaurant;

import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDateTime;

@Service
public class RestaurantService {
    
    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public Restaurant createRestaurant(
        RestaurantRequest request) {

            Restaurant restaurant = new Restaurant();

            restaurant.setName(request.getName());

            restaurant.setOwnerName(request.getOwnerName());

            restaurant.setEmail(request.getEmail());

            restaurant.setContactNumber(request.getContactNumber());

            // map new address fields
            restaurant.setAddress(request.getAddressLine());
            restaurant.setAddressLine(request.getAddressLine());
            restaurant.setLocation(request.getLocation());
            restaurant.setDistrict(request.getDistrict());
            restaurant.setState(request.getState());
            restaurant.setPostalCode(request.getPostalCode());

            restaurant.setCreatedAt(LocalDateTime.now());

            return restaurantRepository.save(restaurant);

        }

    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    } 
}
