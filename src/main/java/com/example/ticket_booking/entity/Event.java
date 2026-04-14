package com.example.ticket_booking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// @Entity tells Spring: "This class = a table in the database"
@Entity
public class Event {

    // @Id = this field is the primary key
    // @GeneratedValue = the database auto-generates this (1, 2, 3...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;        // e.g., "Avengers: Endgame"
    private String venue;       // e.g., "PVR Cinemas, Delhi"
    private int totalSeats;     // e.g., 100
    private int availableSeats; // e.g., 85 (15 already booked)
    private double price;       // e.g., 250.00

    // Default constructor - Spring needs this to create objects
    public Event() {
    }

    // Getters - these let other code READ the fields
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getVenue() {
        return venue;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public double getPrice() {
        return price;
    }

    // Setters - these let other code WRITE to the fields
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
