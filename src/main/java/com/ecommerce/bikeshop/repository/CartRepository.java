package com.ecommerce.bikeshop.repository;

import com.ecommerce.bikeshop.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    // Find cart by user identifier
    Optional<Cart> findByUserId(String userId);
}
