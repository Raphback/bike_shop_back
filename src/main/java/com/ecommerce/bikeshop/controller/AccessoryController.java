package com.ecommerce.bikeshop.controller;

import com.ecommerce.bikeshop.model.Accessory;
import com.ecommerce.bikeshop.service.AccessoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accessories")
@CrossOrigin(origins = "*")
public class AccessoryController {

    @Autowired
    private AccessoryService accessoryService;

    /**
     * GET /api/accessories - Get all accessories
     */
    @GetMapping
    public ResponseEntity<List<Accessory>> getAllAccessories() {
        List<Accessory> accessories = accessoryService.getAllAccessories();
        return ResponseEntity.ok(accessories);
    }

    /**
     * GET /api/accessories/{id} - Get accessory by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<Accessory> getAccessoryById(@PathVariable Long id) {
        return accessoryService.getAccessoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * GET /api/accessories/filter - Filter accessories by price
     * Query parameters:
     * - minPrice (optional): minimum price
     * - maxPrice (optional): maximum price
     */
    @GetMapping("/filter")
    public ResponseEntity<List<Accessory>> filterAccessories(
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice) {

        List<Accessory> accessories = accessoryService.filterAccessories(minPrice, maxPrice);
        return ResponseEntity.ok(accessories);
    }

    /**
     * POST /api/accessories - Create a new accessory
     */
    @PostMapping
    public ResponseEntity<Accessory> createAccessory(@Valid @RequestBody Accessory accessory) {
        Accessory createdAccessory = accessoryService.createAccessory(accessory);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAccessory);
    }

    /**
     * PUT /api/accessories/{id} - Update an accessory
     */
    @PutMapping("/{id}")
    public ResponseEntity<Accessory> updateAccessory(
            @PathVariable Long id,
            @Valid @RequestBody Accessory accessoryDetails) {
        try {
            Accessory updatedAccessory = accessoryService.updateAccessory(id, accessoryDetails);
            return ResponseEntity.ok(updatedAccessory);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/accessories/{id} - Delete an accessory
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccessory(@PathVariable Long id) {
        accessoryService.deleteAccessory(id);
        return ResponseEntity.noContent().build();
    }
}
