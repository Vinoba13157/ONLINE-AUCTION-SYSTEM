package com.example.auctionsystem.controller;

import com.example.auctionsystem.model.AuctionItem;
import com.example.auctionsystem.service.AuctionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;
import java.util.Base64;
import java.util.List;

@Controller
public class AuctionController {

    @Autowired
    private AuctionService auctionService;

    @GetMapping("/")
    public String splash() {
        // Show a short animated splash first
        return "splash";
    }

    @GetMapping("/winning")
    public String winning(Model model, HttpSession session) {
        // Use testuser as default for demo purposes if no session exists
        String username = (String) session.getAttribute("username");
        if (username == null) {
            username = "testuser"; // Default for demo
        }
        final String finalUsername = username;
        
        // Get all won auctions - filter by ended status and winner matching the username
        List<AuctionItem> winningAuctions = auctionService.getAllAuctions().stream()
                .filter(a -> a.isEnded() && a.getWinner() != null && a.getWinner().equals(finalUsername))
                .toList();
        
        model.addAttribute("winningAuctions", winningAuctions);
        model.addAttribute("winningCount", winningAuctions.size());
        model.addAttribute("username", username);
        return "winning";
    }

    @GetMapping("/index")
    public String home(Model model, HttpSession session) {
        model.addAttribute("auctions", auctionService.getAllAuctions());
        model.addAttribute("username", session.getAttribute("username"));
        return "index";
    }

    @PostMapping("/add-item")
    public String addItem(@RequestParam String name,
                          @RequestParam String description,
                          @RequestParam double startingPrice,
                          @RequestParam int duration,
                          @RequestParam(required = false) MultipartFile image) {
        String imageBase64 = null;
        if (image != null && !image.isEmpty()) {
            try {
                byte[] imageBytes = image.getBytes();
                imageBase64 = "data:image/" + getImageType(image.getContentType()) + ";base64," + 
                              Base64.getEncoder().encodeToString(imageBytes);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        auctionService.addAuctionItem(name, description, startingPrice, duration, imageBase64);
        return "redirect:/index";
    }

    private String getImageType(String contentType) {
        if (contentType == null) return "jpeg";
        if (contentType.contains("png")) return "png";
        if (contentType.contains("gif")) return "gif";
        if (contentType.contains("webp")) return "webp";
        return "jpeg";
    }

    @PostMapping("/place-bid")
    public String placeBid(@RequestParam Long id, @RequestParam double bidAmount, HttpSession session) {
        String username = (String) session.getAttribute("username");
        if (username == null) {
            return "redirect:/login";
        }
        auctionService.placeBid(id, bidAmount, username);
        return "redirect:/index";
    }
}
