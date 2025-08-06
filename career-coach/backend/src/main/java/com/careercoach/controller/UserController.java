package com.careercoach.controller;

import com.careercoach.entity.User;
import com.careercoach.repository.UserRepository;
import com.careercoach.dto.MessageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/profile")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<?> getUserProfile() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            // Update last login time
            user.setLastLoginAt(LocalDateTime.now());
            userRepository.save(user);
            
            // Remove password from response
            user.setPassword(null);
            return ResponseEntity.ok(user);
        }
        
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/profile")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<?> updateUserProfile(@RequestBody User updatedUser) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            
            // Update allowed fields
            if (updatedUser.getFirstName() != null) {
                user.setFirstName(updatedUser.getFirstName());
            }
            if (updatedUser.getLastName() != null) {
                user.setLastName(updatedUser.getLastName());
            }
            if (updatedUser.getPhoneNumber() != null) {
                user.setPhoneNumber(updatedUser.getPhoneNumber());
            }
            if (updatedUser.getEducation() != null) {
                user.setEducation(updatedUser.getEducation());
            }
            if (updatedUser.getExperience() != null) {
                user.setExperience(updatedUser.getExperience());
            }
            if (updatedUser.getDomain() != null) {
                user.setDomain(updatedUser.getDomain());
            }
            
            userRepository.save(user);
            
            // Remove password from response
            user.setPassword(null);
            return ResponseEntity.ok(user);
        }
        
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<?> getUserDashboard() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            
            // Create dashboard data (this would be expanded with actual statistics)
            DashboardData dashboardData = new DashboardData();
            dashboardData.setUser(user);
            dashboardData.setTotalCVsUploaded(user.getCvs() != null ? user.getCvs().size() : 0);
            dashboardData.setTotalTestsTaken(user.getTestSessions() != null ? user.getTestSessions().size() : 0);
            dashboardData.setTotalInterviews(user.getInterviewSessions() != null ? user.getInterviewSessions().size() : 0);
            
            return ResponseEntity.ok(dashboardData);
        }
        
        return ResponseEntity.notFound().build();
    }

    // Inner class for dashboard data
    public static class DashboardData {
        private User user;
        private int totalCVsUploaded;
        private int totalTestsTaken;
        private int totalInterviews;
        private Double averageTestScore;
        private Double averageInterviewScore;

        // Getters and setters
        public User getUser() { return user; }
        public void setUser(User user) { 
            this.user = user; 
            if (user != null) user.setPassword(null); // Remove password
        }

        public int getTotalCVsUploaded() { return totalCVsUploaded; }
        public void setTotalCVsUploaded(int totalCVsUploaded) { this.totalCVsUploaded = totalCVsUploaded; }

        public int getTotalTestsTaken() { return totalTestsTaken; }
        public void setTotalTestsTaken(int totalTestsTaken) { this.totalTestsTaken = totalTestsTaken; }

        public int getTotalInterviews() { return totalInterviews; }
        public void setTotalInterviews(int totalInterviews) { this.totalInterviews = totalInterviews; }

        public Double getAverageTestScore() { return averageTestScore; }
        public void setAverageTestScore(Double averageTestScore) { this.averageTestScore = averageTestScore; }

        public Double getAverageInterviewScore() { return averageInterviewScore; }
        public void setAverageInterviewScore(Double averageInterviewScore) { this.averageInterviewScore = averageInterviewScore; }
    }
}