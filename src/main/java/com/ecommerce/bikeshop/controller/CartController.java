package com.ecommerce.bikeshop.controller;

import com.ecommerce.bikeshop.model.Cart;
import com.ecommerce.bikeshop.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
@CrossOrigin(origins = "*")
public class CartController {

    @Autowired
    private CartService cartService;

    /**
     * GET /api/carts/{userId} - Get cart for a specific user
     */
    @GetMapping("/{userId}")
    public ResponseEntity<Cart> getCartByUserId(@PathVariable String userId) {
        Cart cart = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(cart);
    }

    /**
     * POST /api/carts/{userId}/bikes/{bikeId} - Add a bike to the cart
     */
    @PostMapping("/{userId}/bikes/{bikeId}")
    public ResponseEntity<Cart> addBikeToCart(
            @PathVariable String userId,
            @PathVariable Long bikeId) {
        try {
            Cart cart = cartService.addBikeToCart(userId, bikeId);
            return ResponseEntity.ok(cart);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/carts/{userId}/bikes/{bikeId} - Remove a bike from the cart
     */
    @DeleteMapping("/{userId}/bikes/{bikeId}")
    public ResponseEntity<Cart> removeBikeFromCart(
            @PathVariable String userId,
            @PathVariable Long bikeId) {
        try {
            Cart cart = cartService.removeBikeFromCart(userId, bikeId);
            return ResponseEntity.ok(cart);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * POST /api/carts/{userId}/accessories/{accessoryId} - Add an accessory to the
     * cart
     */
    @PostMapping("/{userId}/accessories/{accessoryId}")
    public ResponseEntity<Cart> addAccessoryToCart(
            @PathVariable String userId,
            @PathVariable Long accessoryId) {
        try {
            Cart cart = cartService.addAccessoryToCart(userId, accessoryId);
            return ResponseEntity.ok(cart);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/carts/{userId}/accessories/{accessoryId} - Remove an accessory
     * from the cart
     */
    @DeleteMapping("/{userId}/accessories/{accessoryId}")
    public ResponseEntity<Cart> removeAccessoryFromCart(
            @PathVariable String userId,
            @PathVariable Long accessoryId) {
        try {
            Cart cart = cartService.removeAccessoryFromCart(userId, accessoryId);
            return ResponseEntity.ok(cart);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * DELETE /api/carts/{userId} - Clear the cart
     */
    @DeleteMapping("/{userId}")
    public ResponseEntity<Cart> clearCart(@PathVariable String userId) {
        Cart cart = cartService.clearCart(userId);
        return ResponseEntity.ok(cart);
    }
}
