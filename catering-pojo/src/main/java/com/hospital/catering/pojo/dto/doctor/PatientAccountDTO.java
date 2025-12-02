package com.hospital.catering.pojo.dto.doctor;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;
import java.time.LocalDateTime;

@Data
public class PatientAccountDTO {
    @NotBlank(message = "登录名（手机号）不能为空")
    @Max(value = 50, message = "登录名长度不能超过50字符")
    private String username; // 登录名（手机号）

    @NotBlank(message = "初始密码不能为空")
    @Max(value = 20, message = "密码长度不能超过20字符")
    private String password; // 初始密码

    @NotBlank(message = "患者姓名不能为空")
    @Max(value = 30, message = "患者姓名长度不能超过30字符")
    private String realName; // 患者姓名

    @NotBlank(message = "患者手机号不能为空")
    @Max(value = 20, message = "手机号长度不能超过20字符")
    private String phone; // 患者手机号

    @NotNull(message = "病床ID不能为空")
    private Long bedId; // 病床ID

    @NotNull(message = "入院时间不能为空")
    private LocalDateTime admissionTime; // 入院时间
}