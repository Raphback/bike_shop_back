package com.ecommerce.bikeshop.repository;

import com.ecommerce.bikeshop.model.Accessory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccessoryRepository extends JpaRepository<Accessory, Long> {

    // Find accessories by price range
    List<Accessory> findByPriceBetween(Double minPrice, Double maxPrice);

    // Custom query for flexible filtering by price
    @Query("SELECT a FROM Accessory a WHERE " +
            "(:minPrice IS NULL OR a.price >= :minPrice) AND " +
            "(:maxPrice IS NULL OR a.price <= :maxPrice)")
    List<Accessory> findByFilters(
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice);
}
