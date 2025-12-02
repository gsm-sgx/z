package com.hospital.catering.pojo.dto.common;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;


/**
 * 登录入参DTO
 */
@Data
public class LoginDTO {

    /**
     * 登录账号（支持用户名或手机号）
     */
    @NotBlank(message = "账号/手机号不能为空")
    private String account;

    /**
     * 登录密码
     */
    @NotBlank(message = "密码不能为空")
    private String password;
}