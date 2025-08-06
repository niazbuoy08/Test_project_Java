package com.careercoach.repository;

import com.careercoach.entity.CV;
import com.careercoach.entity.CVStatus;
import com.careercoach.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface CVRepository extends JpaRepository<CV, Long> {
    
    List<CV> findByUser(User user);
    
    List<CV> findByUserOrderByUploadedAtDesc(User user);
    
    List<CV> findByStatus(CVStatus status);
    
    Optional<CV> findTopByUserOrderByUploadedAtDesc(User user);
    
    @Query("SELECT c FROM CV c WHERE c.user.id = :userId AND c.status = :status")
    List<CV> findByUserIdAndStatus(@Param("userId") Long userId, @Param("status") CVStatus status);
    
    @Query("SELECT c FROM CV c WHERE c.overallScore >= :minScore")
    List<CV> findByMinimumScore(@Param("minScore") Double minScore);
    
    @Query("SELECT AVG(c.overallScore) FROM CV c WHERE c.user.id = :userId AND c.status = 'REVIEWED'")
    Double getAverageScoreByUser(@Param("userId") Long userId);
    
    @Query("SELECT COUNT(c) FROM CV c WHERE c.uploadedAt >= :startDate AND c.uploadedAt <= :endDate")
    Long countCVsUploadedInDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT c FROM CV c WHERE c.user.domain = :domain AND c.status = 'REVIEWED' ORDER BY c.overallScore DESC")
    List<CV> findTopScoringCVsByDomain(@Param("domain") String domain);
}