package com.hospital.catering.pojo.dto.doctor;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Max;

@Data
public class PatientQueryDTO {
    @NotBlank(message = "患者手机号不能为空")
    @Max(value = 20, message = "手机号长度不能超过20字符")
    private String phone; // 患者手机号

    @NotBlank(message = "患者姓名不能为空")
    @Max(value = 30, message = "患者姓名长度不能超过30字符")
    private String realName; // 患者姓名
}