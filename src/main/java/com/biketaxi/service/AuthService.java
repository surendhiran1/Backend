package com.biketaxi.service;

import com.biketaxi.dto.AdminDTO;
import com.biketaxi.dto.DriverDTO;
import com.biketaxi.dto.UserDTO;
import com.biketaxi.entity.Admin;
import com.biketaxi.entity.Driver;
import com.biketaxi.entity.DriverStatus;
import com.biketaxi.entity.User;
import com.biketaxi.exception.DuplicateEmailException;
import com.biketaxi.exception.InvalidCredentialsException;
import com.biketaxi.repository.AdminRepository;
import com.biketaxi.repository.DriverRepository;
import com.biketaxi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private AdminRepository adminRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserDTO registerUser(UserDTO userDTO) {
        if (userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already exists");
        }
        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPhone(userDTO.getPhone());
        user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        user.setRole(userDTO.getRole());
        User savedUser = userRepository.save(user);
        return convertUserToDTO(savedUser);
    }

    public DriverDTO registerDriver(DriverDTO driverDTO) {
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
        return convertDriverToDTO(savedDriver);
    }

    public AdminDTO registerAdmin(AdminDTO adminDTO) {
        if (adminRepository.findByEmail(adminDTO.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already exists");
        }
        Admin admin = new Admin();
        admin.setName(adminDTO.getName());
        admin.setEmail(adminDTO.getEmail());
        admin.setPassword(passwordEncoder.encode(adminDTO.getPassword()));
        Admin savedAdmin = adminRepository.save(admin);
        return convertAdminToDTO(savedAdmin);
    }

    public String login(String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            Optional<User> user = userRepository.findByEmail(email);
            if (user.isPresent() && passwordEncoder.matches(password, user.get().getPassword())) {
                return "Login successful as USER";
            }
        } else if (driverRepository.findByEmail(email).isPresent()) {
            Optional<Driver> driver = driverRepository.findByEmail(email);
            if (driver.isPresent() && passwordEncoder.matches(password, driver.get().getPassword())) {
                return "Login successful as DRIVER";
            }
        } else if (adminRepository.findByEmail(email).isPresent()) {
            Optional<Admin> admin = adminRepository.findByEmail(email);
            if (admin.isPresent() && passwordEncoder.matches(password, admin.get().getPassword())) {
                return "Login successful as ADMIN";
            }
        }
        throw new InvalidCredentialsException("Invalid email or password");
    }

    public String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }

    private UserDTO convertUserToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        return dto;
    }

    private DriverDTO convertDriverToDTO(Driver driver) {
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

    private AdminDTO convertAdminToDTO(Admin admin) {
        AdminDTO dto = new AdminDTO();
        dto.setId(admin.getId());
        dto.setName(admin.getName());
        dto.setEmail(admin.getEmail());
        return dto;
    }
}
