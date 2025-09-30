package com.biketaxi.controller;

import com.biketaxi.dto.UserDTO;
import com.biketaxi.dto.DriverDTO;
import com.biketaxi.dto.AdminDTO;
import com.biketaxi.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register/user")
    public ResponseEntity<UserDTO> registerUser(@RequestBody UserDTO userDTO) {
        UserDTO savedUser = authService.registerUser(userDTO);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/register/driver")
    public ResponseEntity<DriverDTO> registerDriver(@RequestBody DriverDTO driverDTO) {
        DriverDTO savedDriver = authService.registerDriver(driverDTO);
        return ResponseEntity.ok(savedDriver);
    }

    @PostMapping("/register/admin")
    public ResponseEntity<AdminDTO> registerAdmin(@RequestBody AdminDTO adminDTO) {
        AdminDTO savedAdmin = authService.registerAdmin(adminDTO);
        return ResponseEntity.ok(savedAdmin);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String email, @RequestParam String password) {
        String token = authService.login(email, password);
        return ResponseEntity.ok(token);
    }
}
