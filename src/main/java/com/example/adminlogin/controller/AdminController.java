package com.example.adminlogin.controller;

import com.example.adminlogin.entities.Admin;
import com.example.adminlogin.entities.ServiceProvider;
import com.example.adminlogin.repository.AdminRepository;
import com.example.adminlogin.repository.ServiceProviderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins="*")
public class AdminController {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private ServiceProviderRepository serviceRepo;



    // ✅ Login API
    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        Optional<Admin> admin = adminRepo.findByUsernameAndPassword(username, password);
        if (admin.isPresent()) {
            return "Login successful! Now fetch service providers at /api/admin/providers";
        } else {
            return "Invalid username or password!";
        }
    }

    // ✅ List service providers (after login)
    @GetMapping("/providers")
    public List<ServiceProvider> getAllProviders() {
        return serviceRepo.findAll();
    }
}

