package com.careercoach.repository;

import com.careercoach.entity.ModuleStatus;
import com.careercoach.entity.TestModule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestModuleRepository extends JpaRepository<TestModule, Long> {
    
    List<TestModule> findByStatus(ModuleStatus status);
    
    List<TestModule> findByDomain(String domain);
    
    List<TestModule> findByCategory(String category);
    
    List<TestModule> findByDomainAndCategory(String domain, String category);
    
    List<TestModule> findByDifficulty(String difficulty);
    
    @Query("SELECT tm FROM TestModule tm WHERE tm.status = 'ACTIVE' ORDER BY tm.name ASC")
    List<TestModule> findActiveModulesOrderByName();
    
    @Query("SELECT tm FROM TestModule tm WHERE tm.domain = :domain AND tm.status = 'ACTIVE'")
    List<TestModule> findActiveModulesByDomain(@Param("domain") String domain);
    
    @Query("SELECT DISTINCT tm.domain FROM TestModule tm WHERE tm.status = 'ACTIVE'")
    List<String> findAllActiveDomains();
    
    @Query("SELECT DISTINCT tm.category FROM TestModule tm WHERE tm.status = 'ACTIVE'")
    List<String> findAllActiveCategories();
    
    @Query("SELECT COUNT(q) FROM TestModule tm JOIN tm.questions q WHERE tm.id = :moduleId AND q.status = 'ACTIVE'")
    Long countActiveQuestionsByModule(@Param("moduleId") Long moduleId);
}