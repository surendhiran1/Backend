package com.biketaxi.service;

import com.biketaxi.dto.RideDTO;
import com.biketaxi.entity.Driver;
import com.biketaxi.entity.DriverStatus;
import com.biketaxi.entity.Ride;
import com.biketaxi.entity.RideStatus;
import com.biketaxi.exception.UserNotFoundException;
import com.biketaxi.repository.DriverRepository;
import com.biketaxi.repository.RideRepository;
import com.biketaxi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DriverRepository driverRepository;

    public RideDTO bookRide(RideDTO rideDTO) {
        if (!userRepository.existsById(rideDTO.getUserId())) {
            throw new UserNotFoundException("User not found");
        }
        Ride ride = new Ride();
        ride.setUserId(rideDTO.getUserId());
        ride.setPickupLocation(rideDTO.getPickupLocation());
        ride.setDropLocation(rideDTO.getDropLocation());
        ride.setFare(rideDTO.getFare());
        ride.setStatus(RideStatus.PENDING);
        ride.setCreatedAt(LocalDateTime.now());
        ride.setUpdatedAt(LocalDateTime.now());
        Ride savedRide = rideRepository.save(ride);
        return convertToDTO(savedRide);
    }

    public RideDTO getRideById(Long id) {
        Optional<Ride> ride = rideRepository.findById(id);
        if (ride.isPresent()) {
            return convertToDTO(ride.get());
        }
        throw new UserNotFoundException("Ride not found");
    }

    public List<RideDTO> getRidesByUserId(Long userId) {
        return rideRepository.findByUserId(userId).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<RideDTO> getRidesByDriverId(Long driverId) {
        return rideRepository.findByDriverId(driverId).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public RideDTO acceptRide(Long rideId, Long driverId) {
        Optional<Ride> rideOpt = rideRepository.findById(rideId);
        Optional<Driver> driverOpt = driverRepository.findById(driverId);
        if (rideOpt.isPresent() && driverOpt.isPresent()) {
            Ride ride = rideOpt.get();
            if (ride.getStatus() == RideStatus.PENDING && driverOpt.get().getStatus() == DriverStatus.APPROVED) {
                ride.setDriverId(driverId);
                ride.setStatus(RideStatus.ACCEPTED);
                ride.setUpdatedAt(LocalDateTime.now());
                Ride savedRide = rideRepository.save(ride);
                return convertToDTO(savedRide);
            }
        }
        throw new UserNotFoundException("Ride or Driver not found or invalid status");
    }

    public RideDTO startRide(Long rideId) {
        Optional<Ride> rideOpt = rideRepository.findById(rideId);
        if (rideOpt.isPresent()) {
            Ride ride = rideOpt.get();
            if (ride.getStatus() == RideStatus.ACCEPTED) {
                ride.setStatus(RideStatus.STARTED);
                ride.setUpdatedAt(LocalDateTime.now());
                Ride savedRide = rideRepository.save(ride);
                return convertToDTO(savedRide);
            }
        }
        throw new UserNotFoundException("Ride not found or invalid status");
    }

    public RideDTO completeRide(Long rideId) {
        Optional<Ride> rideOpt = rideRepository.findById(rideId);
        if (rideOpt.isPresent()) {
            Ride ride = rideOpt.get();
            if (ride.getStatus() == RideStatus.STARTED) {
                ride.setStatus(RideStatus.COMPLETED);
                ride.setUpdatedAt(LocalDateTime.now());
                Ride savedRide = rideRepository.save(ride);
                return convertToDTO(savedRide);
            }
        }
        throw new UserNotFoundException("Ride not found or invalid status");
    }

    public RideDTO cancelRide(Long rideId) {
        Optional<Ride> rideOpt = rideRepository.findById(rideId);
        if (rideOpt.isPresent()) {
            Ride ride = rideOpt.get();
            ride.setStatus(RideStatus.CANCELLED);
            ride.setUpdatedAt(LocalDateTime.now());
            Ride savedRide = rideRepository.save(ride);
            return convertToDTO(savedRide);
        }
        throw new UserNotFoundException("Ride not found");
    }

    private RideDTO convertToDTO(Ride ride) {
        RideDTO dto = new RideDTO();
        dto.setId(ride.getId());
        dto.setUserId(ride.getUserId());
        dto.setDriverId(ride.getDriverId());
        dto.setPickupLocation(ride.getPickupLocation());
        dto.setDropLocation(ride.getDropLocation());
        dto.setFare(ride.getFare());
        dto.setStatus(ride.getStatus());
        dto.setCreatedAt(ride.getCreatedAt());
        dto.setUpdatedAt(ride.getUpdatedAt());
        return dto;
    }
}
