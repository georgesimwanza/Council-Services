package com.examplea.assignment.Controllers;

import com.examplea.assignment.Models.Users;
import com.examplea.assignment.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // allows requests from your JavaFX app
public class registerController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public Users register(@RequestBody Users users) {
        return userRepository.save(users);
    }
    @GetMapping("/{id}")
    public Users getRegister(@PathVariable Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
