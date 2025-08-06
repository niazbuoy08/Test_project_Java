package com.careercoach.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "interview_sessions")
public class InterviewSession {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    private String jobRole;
    private String domain;
    private String experienceLevel; // Fresher, 1-3 years, 3-5 years, etc.
    
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    
    @Enumerated(EnumType.STRING)
    private InterviewType type = InterviewType.GENERAL;
    
    @Enumerated(EnumType.STRING)
    private InterviewStatus status = InterviewStatus.IN_PROGRESS;
    
    private Integer totalQuestions;
    private Integer answeredQuestions;
    private Double totalDuration; // In minutes
    
    // AI Analysis Scores
    private Double overallScore;
    private Double communicationScore;
    private Double confidenceScore;
    private Double technicalScore;
    private Double clarityScore;
    
    // Voice analysis metrics
    private Double speechRate; // Words per minute
    private Integer fillerWordsCount;
    private Double pauseAnalysis;
    private Double volumeConsistency;
    
    // Video analysis metrics (if available)
    private Double eyeContactScore;
    private Double postureScore;
    private Double gestureAnalysis;
    
    @OneToMany(mappedBy = "interviewSession", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<InterviewQuestion> questions;
    
    @Column(columnDefinition = "TEXT")
    private String overallFeedback;
    
    @Column(columnDefinition = "TEXT")
    private String strengths;
    
    @Column(columnDefinition = "TEXT")
    private String improvements;
    
    @Column(columnDefinition = "TEXT")
    private String recommendations;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (startedAt == null) {
            startedAt = LocalDateTime.now();
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }
    
    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }
    
    public String getExperienceLevel() { return experienceLevel; }
    public void setExperienceLevel(String experienceLevel) { this.experienceLevel = experienceLevel; }
    
    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }
    
    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
    
    public InterviewType getType() { return type; }
    public void setType(InterviewType type) { this.type = type; }
    
    public InterviewStatus getStatus() { return status; }
    public void setStatus(InterviewStatus status) { this.status = status; }
    
    public Integer getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(Integer totalQuestions) { this.totalQuestions = totalQuestions; }
    
    public Integer getAnsweredQuestions() { return answeredQuestions; }
    public void setAnsweredQuestions(Integer answeredQuestions) { this.answeredQuestions = answeredQuestions; }
    
    public Double getTotalDuration() { return totalDuration; }
    public void setTotalDuration(Double totalDuration) { this.totalDuration = totalDuration; }
    
    public Double getOverallScore() { return overallScore; }
    public void setOverallScore(Double overallScore) { this.overallScore = overallScore; }
    
    public Double getCommunicationScore() { return communicationScore; }
    public void setCommunicationScore(Double communicationScore) { this.communicationScore = communicationScore; }
    
    public Double getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }
    
    public Double getTechnicalScore() { return technicalScore; }
    public void setTechnicalScore(Double technicalScore) { this.technicalScore = technicalScore; }
    
    public Double getClarityScore() { return clarityScore; }
    public void setClarityScore(Double clarityScore) { this.clarityScore = clarityScore; }
    
    public Double getSpeechRate() { return speechRate; }
    public void setSpeechRate(Double speechRate) { this.speechRate = speechRate; }
    
    public Integer getFillerWordsCount() { return fillerWordsCount; }
    public void setFillerWordsCount(Integer fillerWordsCount) { this.fillerWordsCount = fillerWordsCount; }
    
    public Double getPauseAnalysis() { return pauseAnalysis; }
    public void setPauseAnalysis(Double pauseAnalysis) { this.pauseAnalysis = pauseAnalysis; }
    
    public Double getVolumeConsistency() { return volumeConsistency; }
    public void setVolumeConsistency(Double volumeConsistency) { this.volumeConsistency = volumeConsistency; }
    
    public Double getEyeContactScore() { return eyeContactScore; }
    public void setEyeContactScore(Double eyeContactScore) { this.eyeContactScore = eyeContactScore; }
    
    public Double getPostureScore() { return postureScore; }
    public void setPostureScore(Double postureScore) { this.postureScore = postureScore; }
    
    public Double getGestureAnalysis() { return gestureAnalysis; }
    public void setGestureAnalysis(Double gestureAnalysis) { this.gestureAnalysis = gestureAnalysis; }
    
    public List<InterviewQuestion> getQuestions() { return questions; }
    public void setQuestions(List<InterviewQuestion> questions) { this.questions = questions; }
    
    public String getOverallFeedback() { return overallFeedback; }
    public void setOverallFeedback(String overallFeedback) { this.overallFeedback = overallFeedback; }
    
    public String getStrengths() { return strengths; }
    public void setStrengths(String strengths) { this.strengths = strengths; }
    
    public String getImprovements() { return improvements; }
    public void setImprovements(String improvements) { this.improvements = improvements; }
    
    public String getRecommendations() { return recommendations; }
    public void setRecommendations(String recommendations) { this.recommendations = recommendations; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}