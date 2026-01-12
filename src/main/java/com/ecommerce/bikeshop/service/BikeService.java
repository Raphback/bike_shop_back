package com.ecommerce.bikeshop.service;

import com.ecommerce.bikeshop.model.Bike;
import com.ecommerce.bikeshop.repository.BikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BikeService {

    @Autowired
    private BikeRepository bikeRepository;

    /**
     * Get all bikes
     */
    public List<Bike> getAllBikes() {
        return bikeRepository.findAll();
    }

    /**
     * Get bike by ID
     */
    public Optional<Bike> getBikeById(Long id) {
        return bikeRepository.findById(id);
    }

    /**
     * Filter bikes by category and/or price range
     */
    public List<Bike> filterBikes(String category, Double minPrice, Double maxPrice) {
        return bikeRepository.findByFilters(category, minPrice, maxPrice);
    }

    /**
     * Create a new bike
     */
    public Bike createBike(Bike bike) {
        return bikeRepository.save(bike);
    }

    /**
     * Update an existing bike
     */
    public Bike updateBike(Long id, Bike bikeDetails) {
        Bike bike = bikeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bike not found with id: " + id));

        bike.setName(bikeDetails.getName());
        bike.setCategory(bikeDetails.getCategory());
        bike.setDescription(bikeDetails.getDescription());
        bike.setPrice(bikeDetails.getPrice());

        return bikeRepository.save(bike);
    }

    /**
     * Delete a bike
     */
    public void deleteBike(Long id) {
        bikeRepository.deleteById(id);
    }
}
