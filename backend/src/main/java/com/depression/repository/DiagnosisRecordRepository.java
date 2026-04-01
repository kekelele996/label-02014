package com.depression.repository;

import com.depression.entity.DiagnosisRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface DiagnosisRecordRepository extends JpaRepository<DiagnosisRecord, Long> {
    List<DiagnosisRecord> findByUserIdOrderByCreateTimeDesc(Long userId);
    
    Optional<DiagnosisRecord> findByIdAndUserId(Long id, Long userId);
    
    @Query("SELECT COUNT(d) FROM DiagnosisRecord d")
    Long countTotal();
    
    @Query("SELECT d.level, COUNT(d) FROM DiagnosisRecord d GROUP BY d.level")
    List<Object[]> countByLevel();
}
