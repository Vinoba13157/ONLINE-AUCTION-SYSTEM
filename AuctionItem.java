package com.example.auctionsystem.model;

import java.time.LocalDateTime;

public class AuctionItem {
    private Long id;
    private String name;
    private String description;
    private double startingPrice;
    private double currentBid;
    private LocalDateTime endTime;
    private String winner;
    private String imageBase64; // Store image as Base64

    public AuctionItem() {}

    public AuctionItem(Long id, String name, String description, double startingPrice, int durationMinutes) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startingPrice = startingPrice;
        this.currentBid = startingPrice;
        this.endTime = LocalDateTime.now().plusMinutes(durationMinutes);
        this.winner = null;
        this.imageBase64 = null;
    }

    public AuctionItem(Long id, String name, String description, double startingPrice, int durationMinutes, String imageBase64) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startingPrice = startingPrice;
        this.currentBid = startingPrice;
        this.endTime = LocalDateTime.now().plusMinutes(durationMinutes);
        this.winner = null;
        this.imageBase64 = imageBase64;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getStartingPrice() { return startingPrice; }
    public void setStartingPrice(double startingPrice) { this.startingPrice = startingPrice; }

    public double getCurrentBid() { return currentBid; }
    public void setCurrentBid(double currentBid) { this.currentBid = currentBid; }

    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }

    public String getWinner() { return winner; }
    public void setWinner(String winner) { this.winner = winner; }

    public String getImageBase64() { return imageBase64; }
    public void setImageBase64(String imageBase64) { this.imageBase64 = imageBase64; }

    public boolean isEnded() {
        return LocalDateTime.now().isAfter(endTime);
    }
}
