package com.depression.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "diagnosis_records")
public class DiagnosisRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long questionnaireId;

    @Column(columnDefinition = "TEXT")
    private String answers; // JSON格式存储答案

    @Column(nullable = false)
    private Integer score;

    @Column(length = 50)
    private String level; // 抑郁程度：无/轻度/中度/重度

    @Column(columnDefinition = "TEXT")
    private String suggestion; // 建议

    private LocalDateTime createTime;

    @PrePersist
    public void prePersist() {
        this.createTime = LocalDateTime.now();
    }
}
