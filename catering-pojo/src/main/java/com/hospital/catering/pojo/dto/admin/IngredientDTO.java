package com.hospital.catering.pojo.dto.admin;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;

@Data
public class IngredientDTO {
    private Long id; // 成分ID（新增时无需传）

    @NotBlank(message = "成分名称不能为空")
    @Max(value = 50, message = "成分名称长度不能超过50字符")
    private String name; // 成分名称（唯一）

    @Max(value = 30, message = "成分类别长度不能超过30字符")
    private String category; // 成分类别（如“肉类”“蔬菜”）

    @NotNull(message = "是否常见过敏源不能为空")
    private Integer isCommonAllergen; // 是否常见过敏源：1-是，0-否（枚举：0,1）
}