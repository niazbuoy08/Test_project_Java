package com.careercoach.repository;

import com.careercoach.entity.TestSession;
import com.careercoach.entity.TestStatus;
import com.careercoach.entity.User;
import com.careercoach.entity.TestModule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface TestSessionRepository extends JpaRepository<TestSession, Long> {
    
    List<TestSession> findByUser(User user);
    
    List<TestSession> findByUserOrderByStartedAtDesc(User user);
    
    List<TestSession> findByTestModule(TestModule testModule);
    
    List<TestSession> findByStatus(TestStatus status);
    
    Optional<TestSession> findByUserAndStatusIn(User user, List<TestStatus> statuses);
    
    @Query("SELECT ts FROM TestSession ts WHERE ts.user.id = :userId AND ts.testModule.id = :moduleId ORDER BY ts.startedAt DESC")
    List<TestSession> findByUserAndModule(@Param("userId") Long userId, @Param("moduleId") Long moduleId);
    
    @Query("SELECT ts FROM TestSession ts WHERE ts.user.id = :userId AND ts.status = 'COMPLETED' ORDER BY ts.score DESC")
    List<TestSession> findCompletedTestsByUserOrderByScore(@Param("userId") Long userId);
    
    @Query("SELECT AVG(ts.score) FROM TestSession ts WHERE ts.user.id = :userId AND ts.status = 'COMPLETED'")
    Double getAverageScoreByUser(@Param("userId") Long userId);
    
    @Query("SELECT AVG(ts.score) FROM TestSession ts WHERE ts.testModule.id = :moduleId AND ts.status = 'COMPLETED'")
    Double getAverageScoreByModule(@Param("moduleId") Long moduleId);
    
    @Query("SELECT COUNT(ts) FROM TestSession ts WHERE ts.startedAt >= :startDate AND ts.startedAt <= :endDate")
    Long countSessionsInDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT ts FROM TestSession ts WHERE ts.user.id = :userId AND ts.testModule.domain = :domain AND ts.status = 'COMPLETED' ORDER BY ts.startedAt DESC")
    List<TestSession> findUserSessionsByDomain(@Param("userId") Long userId, @Param("domain") String domain);
    
    @Query("SELECT MAX(ts.score) FROM TestSession ts WHERE ts.user.id = :userId AND ts.testModule.id = :moduleId AND ts.status = 'COMPLETED'")
    Double getBestScoreByUserAndModule(@Param("userId") Long userId, @Param("moduleId") Long moduleId);
}