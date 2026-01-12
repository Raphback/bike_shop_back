package com.ecommerce.bikeshop.repository;

import com.ecommerce.bikeshop.model.Bike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BikeRepository extends JpaRepository<Bike, Long> {

    // Find bikes by category
    List<Bike> findByCategory(String category);

    // Find bikes by price range
    List<Bike> findByPriceBetween(Double minPrice, Double maxPrice);

    // Find bikes by category and price range
    List<Bike> findByCategoryAndPriceBetween(String category, Double minPrice, Double maxPrice);

    // Custom query for flexible filtering
    @Query("SELECT b FROM Bike b WHERE " +
           "(:category IS NULL OR b.category = :category) AND " +
           "(:minPrice IS NULL OR b.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR b.price <= :maxPrice)")
    List<Bike> findByFilters(
        @Param("category") String category,
        @Param("minPrice") Double minPrice,
        @Param("maxPrice") Double maxPrice
    );
}
