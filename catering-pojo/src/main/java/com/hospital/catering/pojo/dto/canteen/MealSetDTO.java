package com.hospital.catering.pojo.dto.canteen;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.math.BigDecimal;

@Data
public class MealSetDTO {
    private Long id; // 套餐ID（新增时无需传）

    @NotBlank(message = "套餐名称不能为空")
    @Max(value = 100, message = "套餐名称长度不能超过100字符")
    private String name; // 套餐名称

    @NotNull(message = "分类ID不能为空")
    private Long categoryId; // 分类ID

    @NotNull(message = "套餐总价不能为空")
    @Min(value = 0, message = "套餐总价不能小于0")
    private BigDecimal price; // 套餐总价

    @Max(value = 500, message = "套餐描述长度不能超过500字符")
    private String description; // 套餐描述

    @Max(value = 200, message = "健康标签长度不能超过200字符")
    private String tags; // 健康标签

    @NotNull(message = "是否上架不能为空")
    private Integer isAvailable; // 是否上架：1-是，0-否（枚举：0,1）
}