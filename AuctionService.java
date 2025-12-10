package com.example.auctionsystem.service;

import com.example.auctionsystem.model.AuctionItem;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AuctionService {
    private final List<AuctionItem> auctions = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public AuctionService() {
        // Initialize with sample auction data
        initializeSampleData();
    }

    private void initializeSampleData() {
        addAuctionItem("Vintage Leather Sofa", "Beautiful vintage leather sofa in excellent condition. Perfect for living room.", 150.00, 120);
        addAuctionItem("Gaming Laptop", "High-performance gaming laptop with RTX 3070, 16GB RAM, 512GB SSD.", 800.00, 180);
        addAuctionItem("Smartwatch", "Latest model smartwatch with heart rate monitor, GPS, and 5-day battery life.", 250.00, 90);
        addAuctionItem("Vintage Camera", "Rare vintage film camera from 1970s, fully functional, collectible item.", 120.00, 150);
        addAuctionItem("Office Desk Set", "Modern office desk with ergonomic chair, perfect for home office setup.", 450.00, 100);
        
        // Add sample finished auctions that user has won
        AuctionItem won1 = new AuctionItem(idGenerator.getAndIncrement(), "Apple AirPods Pro", "Brand new Apple AirPods Pro with noise cancellation and spatial audio.", 120.00, -10);
        won1.setCurrentBid(135.50);
        won1.setWinner("testuser");
        won1.setEndTime(LocalDateTime.now().minusMinutes(5));
        auctions.add(won1);
        
        AuctionItem won2 = new AuctionItem(idGenerator.getAndIncrement(), "Sony Wireless Headphones", "Professional Sony wireless headphones with 20-hour battery life.", 200.00, -5);
        won2.setCurrentBid(215.00);
        won2.setWinner("testuser");
        won2.setEndTime(LocalDateTime.now().minusMinutes(3));
        auctions.add(won2);
        
        AuctionItem won3 = new AuctionItem(idGenerator.getAndIncrement(), "iPad Air", "11-inch iPad Air with 256GB storage, space gray color, excellent condition.", 350.00, -15);
        won3.setCurrentBid(385.75);
        won3.setWinner("testuser");
        won3.setEndTime(LocalDateTime.now().minusHours(2));
        auctions.add(won3);
        
        // Additional winning products
        AuctionItem won4 = new AuctionItem(idGenerator.getAndIncrement(), "Canon EOS Camera", "Professional Canon EOS R5 mirrorless camera with RF mount lens.", 1200.00, -20);
        won4.setCurrentBid(1450.00);
        won4.setWinner("testuser");
        won4.setEndTime(LocalDateTime.now().minusHours(4));
        auctions.add(won4);
        
        AuctionItem won5 = new AuctionItem(idGenerator.getAndIncrement(), "MacBook Pro 14\"", "Apple MacBook Pro 14-inch with M3 Max, 36GB RAM, 1TB SSD. Like new condition.", 1500.00, -8);
        won5.setCurrentBid(1650.99);
        won5.setWinner("testuser");
        won5.setEndTime(LocalDateTime.now().minusHours(1));
        auctions.add(won5);
        
        AuctionItem won6 = new AuctionItem(idGenerator.getAndIncrement(), "Samsung 65\" 4K TV", "Samsung QN65Q80C 4K QLED Smart TV with 120Hz refresh rate and quantum dot technology.", 800.00, -12);
        won6.setCurrentBid(925.50);
        won6.setWinner("testuser");
        won6.setEndTime(LocalDateTime.now().minusHours(3));
        auctions.add(won6);
        
        AuctionItem won7 = new AuctionItem(idGenerator.getAndIncrement(), "DJI Air 3S Drone", "DJI Air 3S drone with 42-minute battery life, 4K camera, and intelligent flight modes.", 999.00, -6);
        won7.setCurrentBid(1050.00);
        won7.setWinner("testuser");
        won7.setEndTime(LocalDateTime.now().minusHours(5));
        auctions.add(won7);
        
        AuctionItem won8 = new AuctionItem(idGenerator.getAndIncrement(), "Dyson V15 Vacuum", "Dyson V15 cordless vacuum with laser dust detection and ultra-quiet operation.", 500.00, -7);
        won8.setCurrentBid(575.99);
        won8.setWinner("testuser");
        won8.setEndTime(LocalDateTime.now().minusMinutes(45));
        auctions.add(won8);
        
        AuctionItem won9 = new AuctionItem(idGenerator.getAndIncrement(), "Bose QuietComfort Ultra", "Bose QuietComfort Ultra noise-canceling headphones with premium sound quality.", 429.00, -10);
        won9.setCurrentBid(465.75);
        won9.setWinner("testuser");
        won9.setEndTime(LocalDateTime.now().minusHours(6));
        auctions.add(won9);
        
        AuctionItem won10 = new AuctionItem(idGenerator.getAndIncrement(), "Nintendo Switch OLED", "Nintendo Switch OLED model with white dock and carrying case, sealed in original packaging.", 300.00, -9);
        won10.setCurrentBid(349.99);
        won10.setWinner("testuser");
        won10.setEndTime(LocalDateTime.now().minusMinutes(30));
        auctions.add(won10);

        // Additional winning products for more variety
        AuctionItem won11 = new AuctionItem(idGenerator.getAndIncrement(), "iPhone 15 Pro", "Apple iPhone 15 Pro 256GB in Natural Titanium, unlocked and ready to use.", 999.00, -25);
        won11.setCurrentBid(1125.00);
        won11.setWinner("testuser");
        won11.setEndTime(LocalDateTime.now().minusHours(8));
        auctions.add(won11);

        AuctionItem won12 = new AuctionItem(idGenerator.getAndIncrement(), "Gaming PC Setup", "Complete gaming PC with RTX 4080, Intel i9, 32GB RAM, 1TB SSD, RGB lighting.", 1800.00, -30);
        won12.setCurrentBid(2100.00);
        won12.setWinner("testuser");
        won12.setEndTime(LocalDateTime.now().minusHours(12));
        auctions.add(won12);

        AuctionItem won13 = new AuctionItem(idGenerator.getAndIncrement(), "Rolex Submariner", "Authentic Rolex Submariner Date watch, stainless steel, black dial, excellent condition.", 8500.00, -45);
        won13.setCurrentBid(9200.00);
        won13.setWinner("testuser");
        won13.setEndTime(LocalDateTime.now().minusDays(1));
        auctions.add(won13);

        AuctionItem won14 = new AuctionItem(idGenerator.getAndIncrement(), "Electric Guitar", "Fender American Ultra II Telecaster, maple neck, vintage white finish, with case.", 1700.00, -20);
        won14.setCurrentBid(1850.00);
        won14.setWinner("testuser");
        won14.setEndTime(LocalDateTime.now().minusHours(6));
        auctions.add(won14);

        AuctionItem won15 = new AuctionItem(idGenerator.getAndIncrement(), "Designer Handbag", "Louis Vuitton Neverfull MM monogram canvas tote bag, authentic with dust bag.", 1200.00, -35);
        won15.setCurrentBid(1350.00);
        won15.setWinner("testuser");
        won15.setEndTime(LocalDateTime.now().minusHours(18));
        auctions.add(won15);

        AuctionItem won16 = new AuctionItem(idGenerator.getAndIncrement(), "Mountain Bike", "Trek Fuel EX 9.8 full suspension mountain bike, carbon frame, 150mm travel.", 4500.00, -40);
        won16.setCurrentBid(4800.00);
        won16.setWinner("testuser");
        won16.setEndTime(LocalDateTime.now().minusDays(2));
        auctions.add(won16);

        AuctionItem won17 = new AuctionItem(idGenerator.getAndIncrement(), "Coffee Machine", "Breville Barista Express espresso machine, built-in grinder, stainless steel.", 600.00, -15);
        won17.setCurrentBid(675.00);
        won17.setWinner("testuser");
        won17.setEndTime(LocalDateTime.now().minusHours(4));
        auctions.add(won17);

        AuctionItem won18 = new AuctionItem(idGenerator.getAndIncrement(), "Wireless Earbuds", "Sony WF-1000XM5 noise-canceling wireless earbuds, premium sound quality.", 280.00, -12);
        won18.setCurrentBid(315.00);
        won18.setWinner("testuser");
        won18.setEndTime(LocalDateTime.now().minusHours(3));
        auctions.add(won18);

        AuctionItem won19 = new AuctionItem(idGenerator.getAndIncrement(), "Smart Home Hub", "Google Nest Hub Max with 10-inch display, smart home control, voice assistant.", 230.00, -18);
        won19.setCurrentBid(265.00);
        won19.setWinner("testuser");
        won19.setEndTime(LocalDateTime.now().minusHours(7));
        auctions.add(won19);

        AuctionItem won20 = new AuctionItem(idGenerator.getAndIncrement(), "Professional Camera Lens", "Canon EF 85mm f/1.2L II USM portrait lens, professional grade optics.", 1800.00, -28);
        won20.setCurrentBid(1950.00);
        won20.setWinner("testuser");
        won20.setEndTime(LocalDateTime.now().minusHours(10));
        auctions.add(won20);
    }

    public List<AuctionItem> getAllAuctions() {
        checkEndedAuctions();
        return auctions;
    }

    public Optional<AuctionItem> getAuctionById(Long id) {
        return auctions.stream().filter(a -> a.getId().equals(id)).findFirst();
    }

    public AuctionItem addAuctionItem(String name, String description, double startingPrice, int durationMinutes) {
        AuctionItem item = new AuctionItem(idGenerator.getAndIncrement(), name, description, startingPrice, durationMinutes);
        auctions.add(item);
        return item;
    }

    public AuctionItem addAuctionItem(String name, String description, double startingPrice, int durationMinutes, String imageBase64) {
        AuctionItem item = new AuctionItem(idGenerator.getAndIncrement(), name, description, startingPrice, durationMinutes, imageBase64);
        auctions.add(item);
        return item;
    }

    public boolean placeBid(Long id, double bidAmount, String bidder) {
        Optional<AuctionItem> auctionOpt = getAuctionById(id);
        if (auctionOpt.isPresent()) {
            AuctionItem auction = auctionOpt.get();
            if (!auction.isEnded() && bidAmount > auction.getCurrentBid()) {
                auction.setCurrentBid(bidAmount);
                if (bidder != null) {
                    auction.setWinner(bidder);
                }
                return true;
            }
        }
        return false;
    }

    private void checkEndedAuctions() {
        LocalDateTime now = LocalDateTime.now();
        auctions.stream()
                .filter(a -> !a.isEnded() && now.isAfter(a.getEndTime()))
                .forEach(a -> a.setWinner("Anonymous")); // In a real app, track bidders
    }
}
