package com.example.auctionsystem.service;

import com.example.auctionsystem.model.User;
import com.example.auctionsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public boolean register(String username, String password) {
        if (findByUsername(username).isPresent()) return false;
        String hashed = passwordEncoder.encode(password);
        User u = new User(username, hashed);
        userRepository.save(u);
        return true;
    }

    public boolean authenticate(String username, String password) {
        return findByUsername(username).map(u -> passwordEncoder.matches(password, u.getPassword())).orElse(false);
    }
}
