package com.biketaxi.controller;

import com.biketaxi.dto.RideDTO;
import com.biketaxi.service.RideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @PostMapping("/book")
    public ResponseEntity<RideDTO> bookRide(@RequestBody RideDTO rideDTO) {
        RideDTO bookedRide = rideService.bookRide(rideDTO);
        return ResponseEntity.ok(bookedRide);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RideDTO> getRideById(@PathVariable Long id) {
        RideDTO ride = rideService.getRideById(id);
        return ResponseEntity.ok(ride);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RideDTO>> getRidesByUser(@PathVariable Long userId) {
        List<RideDTO> rides = rideService.getRidesByUserId(userId);
        return ResponseEntity.ok(rides);
    }

    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<RideDTO>> getRidesByDriver(@PathVariable Long driverId) {
        List<RideDTO> rides = rideService.getRidesByDriverId(driverId);
        return ResponseEntity.ok(rides);
    }

    @PutMapping("/{rideId}/accept/{driverId}")
    public ResponseEntity<RideDTO> acceptRide(@PathVariable Long rideId, @PathVariable Long driverId) {
        RideDTO ride = rideService.acceptRide(rideId, driverId);
        return ResponseEntity.ok(ride);
    }

    @PutMapping("/{rideId}/start")
    public ResponseEntity<RideDTO> startRide(@PathVariable Long rideId) {
        RideDTO ride = rideService.startRide(rideId);
        return ResponseEntity.ok(ride);
    }

    @PutMapping("/{rideId}/complete")
    public ResponseEntity<RideDTO> completeRide(@PathVariable Long rideId) {
        RideDTO ride = rideService.completeRide(rideId);
        return ResponseEntity.ok(ride);
    }

    @PutMapping("/{rideId}/cancel")
    public ResponseEntity<RideDTO> cancelRide(@PathVariable Long rideId) {
        RideDTO ride = rideService.cancelRide(rideId);
        return ResponseEntity.ok(ride);
    }
}
