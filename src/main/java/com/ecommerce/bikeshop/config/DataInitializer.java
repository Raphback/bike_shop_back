package com.ecommerce.bikeshop.config;

import com.ecommerce.bikeshop.model.Accessory;
import com.ecommerce.bikeshop.model.Bike;
import com.ecommerce.bikeshop.repository.AccessoryRepository;
import com.ecommerce.bikeshop.repository.BikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private BikeRepository bikeRepository;

    @Autowired
    private AccessoryRepository accessoryRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize with sample data if database is empty
        if (bikeRepository.count() == 0) {
            bikeRepository.save(new Bike(null, "Mountain Bike Pro", "Mountain",
                    "High-performance mountain bike with full suspension", 1299.99));

            bikeRepository.save(new Bike(null, "Road Racer X1", "Road",
                    "Lightweight carbon fiber road bike for speed enthusiasts", 2499.99));

            bikeRepository.save(new Bike(null, "City Cruiser", "City",
                    "Comfortable city bike perfect for daily commuting", 599.99));

            bikeRepository.save(new Bike(null, "Electric Hybrid", "Electric",
                    "Electric hybrid bike with 50km range", 1899.99));

            bikeRepository.save(new Bike(null, "BMX Freestyle", "BMX",
                    "Durable BMX bike for tricks and stunts", 399.99));

            bikeRepository.save(new Bike(null, "Gravel Adventure", "Gravel",
                    "Versatile gravel bike for mixed terrain", 1599.99));

            System.out.println("Sample bike data initialized!");
        }

        // Initialize accessories if database is empty
        if (accessoryRepository.count() == 0) {
            accessoryRepository.save(new Accessory(null, "Bike Helmet Pro",
                    "Professional cycling helmet with advanced safety features", 89.99));

            accessoryRepository.save(new Accessory(null, "LED Light Set",
                    "Front and rear LED lights for night riding", 34.99));

            accessoryRepository.save(new Accessory(null, "Water Bottle Holder",
                    "Lightweight aluminum water bottle cage", 12.99));

            accessoryRepository.save(new Accessory(null, "Bike Lock Heavy Duty",
                    "U-lock with high security rating", 54.99));

            accessoryRepository.save(new Accessory(null, "Cycling Gloves",
                    "Padded gloves for comfort and grip", 24.99));

            accessoryRepository.save(new Accessory(null, "Bike Pump Portable",
                    "Compact pump with pressure gauge", 19.99));

            accessoryRepository.save(new Accessory(null, "Saddle Bag",
                    "Waterproof bag for tools and essentials", 29.99));

            accessoryRepository.save(new Accessory(null, "Bike Computer GPS",
                    "GPS-enabled cycling computer with heart rate monitor", 149.99));

            System.out.println("Sample accessory data initialized!");
        }
    }
}
