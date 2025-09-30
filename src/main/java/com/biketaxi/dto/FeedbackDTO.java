package com.biketaxi.dto;

import java.time.LocalDateTime;

public class FeedbackDTO {

    private Long id;
    private Long userId;
    private Long driverId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
    private String driverName;

    // Constructors
    public FeedbackDTO() {}

    public FeedbackDTO(Long id, Long userId, Long driverId, Integer rating, String comment, LocalDateTime createdAt, String driverName) {
        this.id = id;
        this.userId = userId;
        this.driverId = driverId;
        this.rating = rating;
        this.comment = comment;
        this.createdAt = createdAt;
        this.driverName = driverName;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }
}
