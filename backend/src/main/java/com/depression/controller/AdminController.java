package com.depression.controller;

import com.depression.common.Result;
import com.depression.dto.LoginResponse;
import com.depression.entity.User;
import com.depression.entity.Questionnaire;
import com.depression.entity.DiagnosisRecord;
import com.depression.security.JwtUtil;
import com.depression.service.UserService;
import com.depression.service.QuestionnaireService;
import com.depression.service.DiagnosisService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final UserService userService;
    private final QuestionnaireService questionnaireService;
    private final DiagnosisService diagnosisService;
    private final JwtUtil jwtUtil;

    @Data
    public static class LoginRequest {
        @NotBlank(message = "用户名不能为空")
        private String username;
        @NotBlank(message = "密码不能为空")
        private String password;
    }

    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            User user = userService.adminLogin(request.getUsername(), request.getPassword());
            String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
            return Result.success(LoginResponse.from(user, token));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 用户管理
    @GetMapping("/users")
    public Result<List<User>> getUsers() {
        List<User> users = userService.findAll();
        users.forEach(u -> u.setPassword(null));
        return Result.success(users);
    }

    @PutMapping("/user")
    public Result<User> updateUser(@RequestBody com.depression.dto.AdminUserUpdateRequest request) {
        User user = new User();
        user.setId(request.getId());
        user.setRealName(request.getRealName());
        user.setPhone(request.getPhone());
        user.setGender(request.getGender());
        user.setAge(request.getAge());
        user.setStatus(request.getStatus());
        User updated = userService.adminUpdate(user);
        updated.setPassword(null);
        return Result.success(updated);
    }

    @DeleteMapping("/user/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return Result.success();
    }

    // 问卷管理
    @GetMapping("/questionnaires")
    public Result<List<Questionnaire>> getQuestionnaires() {
        return Result.success(questionnaireService.findAll());
    }

    @PostMapping("/questionnaire")
    public Result<Questionnaire> addQuestionnaire(@Valid @RequestBody Questionnaire questionnaire) {
        return Result.success(questionnaireService.save(questionnaire));
    }

    @PutMapping("/questionnaire")
    public Result<Questionnaire> updateQuestionnaire(@Valid @RequestBody Questionnaire questionnaire) {
        return Result.success(questionnaireService.save(questionnaire));
    }

    @DeleteMapping("/questionnaire/{id}")
    public Result<Void> deleteQuestionnaire(@PathVariable Long id) {
        questionnaireService.delete(id);
        return Result.success();
    }

    // 诊断记录管理
    @GetMapping("/records")
    public Result<List<DiagnosisRecord>> getRecords() {
        return Result.success(diagnosisService.findAll());
    }

    @DeleteMapping("/record/{id}")
    public Result<Void> deleteRecord(@PathVariable Long id) {
        diagnosisService.delete(id);
        return Result.success();
    }

    // 统计数据
    @GetMapping("/statistics")
    public Result<Map<String, Object>> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("userCount", userService.count());
        stats.put("questionnaireCount", questionnaireService.count());
        stats.put("recordCount", diagnosisService.count());
        stats.put("levelStats", diagnosisService.countByLevel());
        return Result.success(stats);
    }
}
