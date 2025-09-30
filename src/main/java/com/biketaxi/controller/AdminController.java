package com.biketaxi.controller;

import com.biketaxi.dto.AdminDTO;
import com.biketaxi.dto.DriverDTO;
import com.biketaxi.dto.FeedbackDTO;
import com.biketaxi.dto.RideDTO;
import com.biketaxi.dto.UserDTO;
import com.biketaxi.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/users")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = adminService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/drivers")
    public ResponseEntity<List<DriverDTO>> getAllDrivers() {
        List<DriverDTO> drivers = adminService.getAllDrivers();
        return ResponseEntity.ok(drivers);
    }

    @GetMapping("/rides")
    public ResponseEntity<List<RideDTO>> getAllRides() {
        List<RideDTO> rides = adminService.getAllRides();
        return ResponseEntity.ok(rides);
    }

    @GetMapping("/feedbacks")
    public ResponseEntity<List<FeedbackDTO>> getAllFeedbacks() {
        List<FeedbackDTO> feedbacks = adminService.getAllFeedbacks();
        return ResponseEntity.ok(feedbacks);
    }
}
