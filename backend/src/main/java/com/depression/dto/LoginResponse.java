package com.depression.dto;

import com.depression.entity.User;
import lombok.Data;

@Data
public class LoginResponse {
    private Long id;
    private String username;
    private String realName;
    private String phone;
    private String gender;
    private Integer age;
    private Integer role;
    private String token;

    public static LoginResponse from(User user, String token) {
        LoginResponse resp = new LoginResponse();
        resp.setId(user.getId());
        resp.setUsername(user.getUsername());
        resp.setRealName(user.getRealName());
        resp.setPhone(user.getPhone());
        resp.setGender(user.getGender());
        resp.setAge(user.getAge());
        resp.setRole(user.getRole());
        resp.setToken(token);
        return resp;
    }
}
