package com.hospital.catering.pojo.dto.canteen;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.math.BigDecimal;
import java.util.List;

@Data
public class DishDTO {
    private Long id; // 菜品ID（新增时无需传）

    @NotBlank(message = "菜品名称不能为空")
    @Max(value = 100, message = "菜品名称长度不能超过100字符")
    private String name; // 菜品名称

    @NotNull(message = "分类ID不能为空")
    private Long categoryId; // 分类ID

    @NotNull(message = "单价不能为空")
    @Min(value = 0, message = "单价不能小于0")
    private BigDecimal price; // 单价

    @Max(value = 255, message = "图片URL长度不能超过255字符")
    private String imageUrl; // 图片URL

    @Max(value = 500, message = "描述长度不能超过500字符")
    private String description; // 描述

    @NotNull(message = "营养信息ID不能为空")
    private Long nutritionInfoId; // 营养信息ID

    @Max(value = 200, message = "辅助标签长度不能超过200字符")
    private String tags; // 辅助标签

    @NotNull(message = "是否上架不能为空")
    private Integer isAvailable; // 是否上架：1-是，0-否（枚举：0,1）

    private List<Long> ingredientIds; // 成分ID列表（可选）
}