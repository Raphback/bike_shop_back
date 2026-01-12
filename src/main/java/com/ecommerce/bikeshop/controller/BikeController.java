package com.ecommerce.bikeshop.controller;

import com.ecommerce.bikeshop.model.Bike;
import com.ecommerce.bikeshop.service.BikeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bikes")
@CrossOrigin(origins = "*")
public class BikeController {

    @Autowired
    private BikeService bikeService;

    /**
     * GET /api/bikes - Get all bikes
     */
    @GetMapping
    public ResponseEntity<List<Bike>> getAllBikes() {
        List<Bike> bikes = bikeService.getAllBikes();
        return ResponseEntity.ok(bikes);
    }

    /**
     * GET /api/bikes/{id} - Get bike by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Bike> getBikeById(@PathVariable Long id) {
        return bikeService.getBikeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/bikes/filter - Filter bikes by category and/or price
     * Query parameters:
     * - category (optional): filter by category
     * - minPrice (optional): minimum price
     * - maxPrice (optional): maximum price
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Bike>> filterBikes(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {

        List<Bike> bikes = bikeService.filterBikes(category, minPrice, maxPrice);
        return ResponseEntity.ok(bikes);
    }

    /**
     * POST /api/bikes - Create a new bike
     */
    @PostMapping
    public ResponseEntity<Bike> createBike(@Valid @RequestBody Bike bike) {
        Bike createdBike = bikeService.createBike(bike);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdBike);
    }

    /**
     * PUT /api/bikes/{id} - Update a bike
     */
    @PutMapping("/{id}")
    public ResponseEntity<Bike> updateBike(
            @PathVariable Long id,
            @Valid @RequestBody Bike bikeDetails) {
        try {
            Bike updatedBike = bikeService.updateBike(id, bikeDetails);
            return ResponseEntity.ok(updatedBike);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/bikes/{id} - Delete a bike
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBike(@PathVariable Long id) {
        bikeService.deleteBike(id);
        return ResponseEntity.noContent().build();
    }
}
