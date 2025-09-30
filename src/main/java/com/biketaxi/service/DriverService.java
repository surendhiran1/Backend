package com.biketaxi.service;

import com.biketaxi.dto.DriverDTO;
import com.biketaxi.entity.Driver;
import com.biketaxi.entity.DriverStatus;
import com.biketaxi.exception.DuplicateEmailException;
import com.biketaxi.exception.UserNotFoundException;
import com.biketaxi.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DriverService {

    @Autowired
    private DriverRepository driverRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public DriverDTO createDriver(DriverDTO driverDTO) {
        if (driverRepository.findByEmail(driverDTO.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already exists");
        }
        Driver driver = new Driver();
        driver.setName(driverDTO.getName());
        driver.setEmail(driverDTO.getEmail());
        driver.setPhone(driverDTO.getPhone());
        driver.setPassword(passwordEncoder.encode(driverDTO.getPassword()));
        driver.setBikeType(driverDTO.getBikeType());
        driver.setLicenseNumber(driverDTO.getLicenseNumber());
        driver.setRcNumber(driverDTO.getRcNumber());
        driver.setInsuranceNumber(driverDTO.getInsuranceNumber());
        driver.setProfilePicture(driverDTO.getProfilePicture());
        driver.setStatus(DriverStatus.PENDING);
        driver.setRating(0.0);
        Driver savedDriver = driverRepository.save(driver);
        return convertToDTO(savedDriver);
    }

    public List<DriverDTO> getAllDrivers() {
        return driverRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public DriverDTO getDriverById(Long id) {
        Optional<Driver> driver = driverRepository.findById(id);
        if (driver.isPresent()) {
            return convertToDTO(driver.get());
        }
        throw new UserNotFoundException("Driver not found");
    }

    public DriverDTO updateDriver(Long id, DriverDTO driverDTO) {
        Optional<Driver> existingDriver = driverRepository.findById(id);
        if (existingDriver.isPresent()) {
            Driver driver = existingDriver.get();
            driver.setName(driverDTO.getName());
            driver.setEmail(driverDTO.getEmail());
            driver.setPhone(driverDTO.getPhone());
            if (driverDTO.getPassword() != null) {
                driver.setPassword(passwordEncoder.encode(driverDTO.getPassword()));
            }
            driver.setBikeType(driverDTO.getBikeType());
            driver.setLicenseNumber(driverDTO.getLicenseNumber());
            driver.setRcNumber(driverDTO.getRcNumber());
            driver.setInsuranceNumber(driverDTO.getInsuranceNumber());
            driver.setProfilePicture(driverDTO.getProfilePicture());
            driver.setStatus(driverDTO.getStatus());
            driver.setRating(driverDTO.getRating());
            Driver savedDriver = driverRepository.save(driver);
            return convertToDTO(savedDriver);
        }
        throw new UserNotFoundException("Driver not found");
    }

    public void approveDriver(Long id) {
        Optional<Driver> driver = driverRepository.findById(id);
        if (driver.isPresent()) {
            driver.get().setStatus(DriverStatus.APPROVED);
            driverRepository.save(driver.get());
        } else {
            throw new UserNotFoundException("Driver not found");
        }
    }

    public void blockDriver(Long id) {
        Optional<Driver> driver = driverRepository.findById(id);
        if (driver.isPresent()) {
            driver.get().setStatus(DriverStatus.BLOCKED);
            driverRepository.save(driver.get());
        } else {
            throw new UserNotFoundException("Driver not found");
        }
    }

    public DriverDTO updateDriverStatus(Long id, DriverStatus status) {
        Optional<Driver> driver = driverRepository.findById(id);
        if (driver.isPresent()) {
            driver.get().setStatus(status);
            Driver savedDriver = driverRepository.save(driver.get());
            return convertToDTO(savedDriver);
        } else {
            throw new UserNotFoundException("Driver not found");
        }
    }

    public void deleteDriver(Long id) {
        if (!driverRepository.existsById(id)) {
            throw new UserNotFoundException("Driver not found");
        }
        driverRepository.deleteById(id);
    }

    public void updateDriverRating(Long driverId) {
        List<Driver> drivers = driverRepository.findByStatus(DriverStatus.APPROVED);
        // Assuming feedback is handled elsewhere, but for now, placeholder
        // In real, calculate average from feedbacks
    }

    private DriverDTO convertToDTO(Driver driver) {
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
}
