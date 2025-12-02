package com.hospital.catering.pojo.dto.admin;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;

@Data
public class UserAccountDTO {
    @NotBlank(message = "登录名（手机号）不能为空")
    @Max(value = 50, message = "登录名长度不能超过50字符")
    private String username; // 登录名（手机号）

    @NotBlank(message = "初始密码不能为空")
    @Max(value = 20, message = "密码长度不能超过20字符")
    private String password; // 初始密码（BCrypt加密前）

    @NotBlank(message = "真实姓名不能为空")
    @Max(value = 30, message = "真实姓名长度不能超过30字符")
    private String realName; // 真实姓名

    @NotBlank(message = "手机号不能为空")
    @Max(value = 20, message = "手机号长度不能超过20字符")
    private String phone; // 手机号

    @NotNull(message = "角色类型不能为空")
    private Integer role; // 角色：1-医护人员，2-食堂，3-配送员（枚举：1,2,3）
}