package com.depression.dto;

import lombok.Data;

@Data
public class UserUpdateRequest {
    private String realName;
    private String phone;
    private String gender;
    private Integer age;
}
