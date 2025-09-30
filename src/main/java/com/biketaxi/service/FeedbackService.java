package com.biketaxi.service;

import com.biketaxi.dto.FeedbackDTO;
import com.biketaxi.entity.Driver;
import com.biketaxi.entity.Feedback;
import com.biketaxi.exception.UserNotFoundException;
import com.biketaxi.repository.DriverRepository;
import com.biketaxi.repository.FeedbackRepository;
import com.biketaxi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DriverRepository driverRepository;

    public FeedbackDTO submitFeedback(FeedbackDTO feedbackDTO) {
        if (!userRepository.existsById(feedbackDTO.getUserId()) || !driverRepository.existsById(feedbackDTO.getDriverId())) {
            throw new UserNotFoundException("User or Driver not found");
        }
        Feedback feedback = new Feedback();
        feedback.setUserId(feedbackDTO.getUserId());
        feedback.setDriverId(feedbackDTO.getDriverId());
        feedback.setRating(feedbackDTO.getRating());
        feedback.setComment(feedbackDTO.getComment());
        feedback.setCreatedAt(feedbackDTO.getCreatedAt());
        Feedback savedFeedback = feedbackRepository.save(feedback);
        updateDriverRating(feedbackDTO.getDriverId());
        return convertToDTO(savedFeedback);
    }

    public List<FeedbackDTO> getAllFeedback() {
        return feedbackRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<FeedbackDTO> getFeedbacksByDriverId(Long driverId) {
        return feedbackRepository.findByDriverId(driverId).stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private void updateDriverRating(Long driverId) {
        List<Feedback> feedbacks = feedbackRepository.findByDriverId(driverId);
        double averageRating = feedbacks.stream().mapToInt(Feedback::getRating).average().orElse(0.0);
        Optional<Driver> driverOpt = driverRepository.findById(driverId);
        if (driverOpt.isPresent()) {
            Driver driver = driverOpt.get();
            driver.setRating(averageRating);
            driverRepository.save(driver);
        }
    }

    private FeedbackDTO convertToDTO(Feedback feedback) {
        Optional<Driver> driver = driverRepository.findById(feedback.getDriverId());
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
