package com.depression.dto;

import lombok.Data;

@Data
public class AdminUserUpdateRequest {
    private Long id;
    private String realName;
    private String phone;
    private String gender;
    private Integer age;
    private Integer status;
}
