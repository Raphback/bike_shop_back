package com.ecommerce.bikeshop.service;

import com.ecommerce.bikeshop.model.Accessory;
import com.ecommerce.bikeshop.repository.AccessoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccessoryService {

    @Autowired
    private AccessoryRepository accessoryRepository;

    /**
     * Get all accessories
     */
    public List<Accessory> getAllAccessories() {
        return accessoryRepository.findAll();
    }

    /**
     * Get accessory by ID
     */
    public Optional<Accessory> getAccessoryById(Long id) {
        return accessoryRepository.findById(id);
    }

    /**
     * Filter accessories by price range
     */
    public List<Accessory> filterAccessories(Double minPrice, Double maxPrice) {
        return accessoryRepository.findByFilters(minPrice, maxPrice);
    }

    /**
     * Create a new accessory
     */
    public Accessory createAccessory(Accessory accessory) {
        return accessoryRepository.save(accessory);
    }

    /**
     * Update an existing accessory
     */
    public Accessory updateAccessory(Long id, Accessory accessoryDetails) {
        Accessory accessory = accessoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Accessory not found with id: " + id));

        accessory.setName(accessoryDetails.getName());
        accessory.setDescription(accessoryDetails.getDescription());
        accessory.setPrice(accessoryDetails.getPrice());

        return accessoryRepository.save(accessory);
    }

    /**
     * Delete an accessory
     */
    public void deleteAccessory(Long id) {
        accessoryRepository.deleteById(id);
    }
}
