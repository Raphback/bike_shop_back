package com.ecommerce.bikeshop.service;

import com.ecommerce.bikeshop.model.Accessory;
import com.ecommerce.bikeshop.model.Bike;
import com.ecommerce.bikeshop.model.Cart;
import com.ecommerce.bikeshop.repository.AccessoryRepository;
import com.ecommerce.bikeshop.repository.BikeRepository;
import com.ecommerce.bikeshop.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private BikeRepository bikeRepository;

    @Autowired
    private AccessoryRepository accessoryRepository;

    /**
     * Get cart by user ID (create if doesn't exist)
     */
    public Cart getCartByUserId(String userId) {
        return cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUserId(userId);
                    newCart.setBikes(new ArrayList<>());
                    newCart.setAccessories(new ArrayList<>());
                    return cartRepository.save(newCart);
                });
    }

    /**
     * Add a bike to the cart
     */
    public Cart addBikeToCart(String userId, Long bikeId) {
        Cart cart = getCartByUserId(userId);
        Bike bike = bikeRepository.findById(bikeId)
                .orElseThrow(() -> new RuntimeException("Bike not found with id: " + bikeId));

        // Add bike to cart if not already present
        if (!cart.getBikes().contains(bike)) {
            cart.getBikes().add(bike);
            return cartRepository.save(cart);
        }

        return cart;
    }

    /**
     * Remove a bike from the cart
     */
    public Cart removeBikeFromCart(String userId, Long bikeId) {
        Cart cart = getCartByUserId(userId);
        Bike bike = bikeRepository.findById(bikeId)
                .orElseThrow(() -> new RuntimeException("Bike not found with id: " + bikeId));

        cart.getBikes().remove(bike);
        return cartRepository.save(cart);
    }

    /**
     * Add an accessory to the cart
     */
    public Cart addAccessoryToCart(String userId, Long accessoryId) {
        Cart cart = getCartByUserId(userId);
        Accessory accessory = accessoryRepository.findById(accessoryId)
                .orElseThrow(() -> new RuntimeException("Accessory not found with id: " + accessoryId));

        // Add accessory to cart if not already present
        if (!cart.getAccessories().contains(accessory)) {
            cart.getAccessories().add(accessory);
            return cartRepository.save(cart);
        }

        return cart;
    }

    /**
     * Remove an accessory from the cart
     */
    public Cart removeAccessoryFromCart(String userId, Long accessoryId) {
        Cart cart = getCartByUserId(userId);
        Accessory accessory = accessoryRepository.findById(accessoryId)
                .orElseThrow(() -> new RuntimeException("Accessory not found with id: " + accessoryId));

        cart.getAccessories().remove(accessory);
        return cartRepository.save(cart);
    }

    /**
     * Clear the cart
     */
    public Cart clearCart(String userId) {
        Cart cart = getCartByUserId(userId);
        cart.getBikes().clear();
        cart.getAccessories().clear();
        return cartRepository.save(cart);
    }
}
