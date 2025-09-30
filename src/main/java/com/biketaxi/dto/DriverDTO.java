package com.biketaxi.dto;

import com.biketaxi.entity.BikeType;
import com.biketaxi.entity.DriverStatus;

public class DriverDTO {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String password;
    private BikeType bikeType;
    private String licenseNumber;
    private String rcNumber;
    private String insuranceNumber;
    private String profilePicture;
    private DriverStatus status;
    private Double rating;

    // Constructors
    public DriverDTO() {}

    public DriverDTO(Long id, String name, String email, String phone, String password, BikeType bikeType, String licenseNumber, String rcNumber, String insuranceNumber, String profilePicture, DriverStatus status, Double rating) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.bikeType = bikeType;
        this.licenseNumber = licenseNumber;
        this.rcNumber = rcNumber;
        this.insuranceNumber = insuranceNumber;
        this.profilePicture = profilePicture;
        this.status = status;
        this.rating = rating;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public BikeType getBikeType() {
        return bikeType;
    }

    public void setBikeType(BikeType bikeType) {
        this.bikeType = bikeType;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getRcNumber() {
        return rcNumber;
    }

    public void setRcNumber(String rcNumber) {
        this.rcNumber = rcNumber;
    }

    public String getInsuranceNumber() {
        return insuranceNumber;
    }

    public void setInsuranceNumber(String insuranceNumber) {
        this.insuranceNumber = insuranceNumber;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public void setStatus(DriverStatus status) {
        this.status = status;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }
}
