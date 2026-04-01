package com.depression.controller;

import com.depression.common.Result;
import com.depression.dto.LoginResponse;
import com.depression.entity.User;
import com.depression.security.JwtUtil;
import com.depression.service.UserService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final JwtUtil jwtUtil;

    @Data
    public static class LoginRequest {
        @NotBlank(message = "用户名不能为空")
        private String username;
        @NotBlank(message = "密码不能为空")
        private String password;
    }

    @PostMapping("/register")
    public Result<User> register(@Valid @RequestBody User user) {
        try {
            User saved = userService.register(user);
            saved.setPassword(null); // 不返回密码
            return Result.success(saved);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        try {
            User user = userService.login(request.getUsername(), request.getPassword());
            String token = jwtUtil.generateToken(user.getId(), user.getUsername(), user.getRole());
            return Result.success(LoginResponse.from(user, token));
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/info")
    public Result<User> getInfo(Authentication auth) {
        Long userId = (Long) auth.getPrincipal();
        return userService.findById(userId)
                .map(user -> {
                    user.setPassword(null);
                    return Result.success(user);
                })
                .orElse(Result.error("用户不存在"));
    }

    @PutMapping("/update")
    public Result<User> update(@RequestBody com.depression.dto.UserUpdateRequest request, Authentication auth) {
        try {
            Long userId = (Long) auth.getPrincipal();
            User user = new User();
            user.setId(userId);
            user.setRealName(request.getRealName());
            user.setPhone(request.getPhone());
            user.setGender(request.getGender());
            user.setAge(request.getAge());
            User updated = userService.update(user);
            updated.setPassword(null);
            return Result.success(updated);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
