package com.ecommerce.bikeshop.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carts")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "User identifier is required")
    @Column(nullable = false, unique = true)
    private String userId;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "cart_bikes", joinColumns = @JoinColumn(name = "cart_id"), inverseJoinColumns = @JoinColumn(name = "bike_id"))
    private List<Bike> bikes = new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "cart_accessories", joinColumns = @JoinColumn(name = "cart_id"), inverseJoinColumns = @JoinColumn(name = "accessory_id"))
    private List<Accessory> accessories = new ArrayList<>();

    // Constructors
    public Cart() {
    }

    public Cart(Long id, String userId, List<Bike> bikes, List<Accessory> accessories) {
        this.id = id;
        this.userId = userId;
        this.bikes = bikes != null ? bikes : new ArrayList<>();
        this.accessories = accessories != null ? accessories : new ArrayList<>();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<Bike> getBikes() {
        return bikes;
    }

    public void setBikes(List<Bike> bikes) {
        this.bikes = bikes;
    }

    public List<Accessory> getAccessories() {
        return accessories;
    }

    public void setAccessories(List<Accessory> accessories) {
        this.accessories = accessories;
    }
}
