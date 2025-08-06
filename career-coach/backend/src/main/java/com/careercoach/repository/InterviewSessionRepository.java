package com.careercoach.repository;

import com.careercoach.entity.InterviewSession;
import com.careercoach.entity.InterviewStatus;
import com.careercoach.entity.InterviewType;
import com.careercoach.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface InterviewSessionRepository extends JpaRepository<InterviewSession, Long> {
    
    List<InterviewSession> findByUser(User user);
    
    List<InterviewSession> findByUserOrderByStartedAtDesc(User user);
    
    List<InterviewSession> findByStatus(InterviewStatus status);
    
    List<InterviewSession> findByType(InterviewType type);
    
    List<InterviewSession> findByDomain(String domain);
    
    Optional<InterviewSession> findByUserAndStatusIn(User user, List<InterviewStatus> statuses);
    
    @Query("SELECT is FROM InterviewSession is WHERE is.user.id = :userId AND is.status = 'COMPLETED' ORDER BY is.overallScore DESC")
    List<InterviewSession> findCompletedInterviewsByUserOrderByScore(@Param("userId") Long userId);
    
    @Query("SELECT AVG(is.overallScore) FROM InterviewSession is WHERE is.user.id = :userId AND is.status = 'COMPLETED'")
    Double getAverageScoreByUser(@Param("userId") Long userId);
    
    @Query("SELECT AVG(is.communicationScore) FROM InterviewSession is WHERE is.user.id = :userId AND is.status = 'COMPLETED'")
    Double getAverageCommunicationScoreByUser(@Param("userId") Long userId);
    
    @Query("SELECT AVG(is.confidenceScore) FROM InterviewSession is WHERE is.user.id = :userId AND is.status = 'COMPLETED'")
    Double getAverageConfidenceScoreByUser(@Param("userId") Long userId);
    
    @Query("SELECT COUNT(is) FROM InterviewSession is WHERE is.startedAt >= :startDate AND is.startedAt <= :endDate")
    Long countInterviewsInDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT is FROM InterviewSession is WHERE is.user.id = :userId AND is.domain = :domain AND is.status = 'COMPLETED' ORDER BY is.startedAt DESC")
    List<InterviewSession> findUserInterviewsByDomain(@Param("userId") Long userId, @Param("domain") String domain);
    
    @Query("SELECT is FROM InterviewSession is WHERE is.jobRole = :jobRole AND is.status = 'COMPLETED' ORDER BY is.overallScore DESC")
    List<InterviewSession> findTopPerformersByJobRole(@Param("jobRole") String jobRole);
    
    @Query("SELECT DISTINCT is.jobRole FROM InterviewSession is WHERE is.status = 'COMPLETED'")
    List<String> findAllJobRoles();
    
    @Query("SELECT MAX(is.overallScore) FROM InterviewSession is WHERE is.user.id = :userId AND is.status = 'COMPLETED'")
    Double getBestScoreByUser(@Param("userId") Long userId);
}