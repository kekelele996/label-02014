package com.depression.controller;

import com.depression.common.Result;
import com.depression.dto.DiagnosisSubmitRequest;
import com.depression.entity.DiagnosisRecord;
import com.depression.entity.Questionnaire;
import com.depression.service.DiagnosisService;
import com.depression.service.QuestionnaireService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/diagnosis")
@RequiredArgsConstructor
public class DiagnosisController {
    private final DiagnosisService diagnosisService;
    private final QuestionnaireService questionnaireService;

    @GetMapping("/questionnaires")
    public Result<List<Questionnaire>> getQuestionnaires() {
        return Result.success(questionnaireService.findActive());
    }

    @GetMapping("/questionnaire/{id}")
    public Result<Questionnaire> getQuestionnaire(@PathVariable Long id) {
        return questionnaireService.findById(id)
                .map(Result::success)
                .orElse(Result.error("问卷不存在"));
    }

    @PostMapping("/submit")
    public Result<DiagnosisRecord> submit(@Valid @RequestBody DiagnosisSubmitRequest request, 
                                          Authentication auth) {
        try {
            Long userId = (Long) auth.getPrincipal();
            return Result.success(diagnosisService.submit(userId, request));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/records")
    public Result<List<DiagnosisRecord>> getRecords(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return Result.success(diagnosisService.findByUserId(userId));
    }

    @GetMapping("/record/{id}")
    public Result<DiagnosisRecord> getRecord(@PathVariable Long id, Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return diagnosisService.findByIdAndUserId(id, userId)
                .map(Result::success)
                .orElse(Result.error("记录不存在"));
    }
}
