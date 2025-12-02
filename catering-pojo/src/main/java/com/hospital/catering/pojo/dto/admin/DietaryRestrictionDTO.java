package com.hospital.catering.pojo.dto.admin;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Max;

@Data
public class DietaryRestrictionDTO {
    @NotBlank(message = "限制名称不能为空")
    @Max(value = 50, message = "限制名称长度不能超过50字符")
    private String name; // 限制名称（如“低糖”“低盐”）

    @Max(value = 200, message = "限制描述长度不能超过200字符")
    private String description; // 限制描述
}