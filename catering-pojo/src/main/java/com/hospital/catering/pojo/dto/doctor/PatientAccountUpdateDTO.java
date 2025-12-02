package com.hospital.catering.pojo.dto.doctor;

import lombok.Data;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;

@Data
public class PatientAccountUpdateDTO {
    @NotNull(message = "患者ID不能为空")
    private Long userId; // 患者ID

    @Max(value = 30, message = "患者姓名长度不能超过30字符")
    private String realName; // 患者姓名（可选）

    @Max(value = 20, message = "手机号长度不能超过20字符")
    private String phone; // 患者手机号（可选）
}