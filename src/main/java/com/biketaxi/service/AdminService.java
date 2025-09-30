package com.biketaxi.service;

import com.biketaxi.dto.AdminDTO;
import com.biketaxi.dto.DriverDTO;
import com.biketaxi.dto.FeedbackDTO;
import com.biketaxi.dto.RideDTO;
import com.biketaxi.dto.UserDTO;
import com.biketaxi.entity.Admin;
import com.biketaxi.exception.DuplicateEmailException;
import com.biketaxi.exception.UserNotFoundException;
import com.biketaxi.repository.AdminRepository;
import com.biketaxi.repository.DriverRepository;
import com.biketaxi.repository.FeedbackRepository;
import com.biketaxi.repository.RideRepository;
import com.biketaxi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private FeedbackRepository feedbackRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AdminDTO createAdmin(AdminDTO adminDTO) {
        if (adminRepository.findByEmail(adminDTO.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already exists");
        }
        Admin admin = new Admin();
        admin.setName(adminDTO.getName());
        admin.setEmail(adminDTO.getEmail());
        admin.setPassword(passwordEncoder.encode(adminDTO.getPassword()));
        Admin savedAdmin = adminRepository.save(admin);
        return convertToDTO(savedAdmin);
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(this::convertUserToDTO).collect(Collectors.toList());
    }

    public List<DriverDTO> getAllDrivers() {
        return driverRepository.findAll().stream().map(this::convertDriverToDTO).collect(Collectors.toList());
    }

    public List<RideDTO> getAllRides() {
        return rideRepository.findAll().stream().map(this::convertRideToDTO).collect(Collectors.toList());
    }

    public List<FeedbackDTO> getAllFeedbacks() {
        return feedbackRepository.findAll().stream().map(this::convertFeedbackToDTO).collect(Collectors.toList());
    }

    private AdminDTO convertToDTO(Admin admin) {
        AdminDTO dto = new AdminDTO();
        dto.setId(admin.getId());
        dto.setName(admin.getName());
        dto.setEmail(admin.getEmail());
        return dto;
    }

    private UserDTO convertUserToDTO(com.biketaxi.entity.User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        return dto;
    }

    private DriverDTO convertDriverToDTO(com.biketaxi.entity.Driver driver) {
        DriverDTO dto = new DriverDTO();
        dto.setId(driver.getId());
        dto.setName(driver.getName());
        dto.setEmail(driver.getEmail());
        dto.setPhone(driver.getPhone());
        dto.setBikeType(driver.getBikeType());
        dto.setLicenseNumber(driver.getLicenseNumber());
        dto.setRcNumber(driver.getRcNumber());
        dto.setInsuranceNumber(driver.getInsuranceNumber());
        dto.setProfilePicture(driver.getProfilePicture());
        dto.setStatus(driver.getStatus());
        dto.setRating(driver.getRating());
        return dto;
    }

    private RideDTO convertRideToDTO(com.biketaxi.entity.Ride ride) {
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

    private FeedbackDTO convertFeedbackToDTO(com.biketaxi.entity.Feedback feedback) {
        Optional<com.biketaxi.entity.Driver> driver = driverRepository.findById(feedback.getDriverId());
        String driverName = driver.isPresent() ? driver.get().getName() : "Unknown";
        FeedbackDTO dto = new FeedbackDTO();
        dto.setId(feedback.getId());
        dto.setUserId(feedback.getUserId());
        dto.setDriverId(feedback.getDriverId());
        dto.setRating(feedback.getRating());
        dto.setComment(feedback.getComment());
        dto.setCreatedAt(feedback.getCreatedAt());
        dto.setDriverName(driverName);
        return dto;
    }
}
