package com.hospital.catering.pojo.vo.canteen;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class MealSetGroupItemVO {
    private Long id; // 组明细ID
    private Long dishId; // 菜品ID
    private String dishName; // 菜品名称
    private String imageUrl; // 菜品图片
    private BigDecimal price; // 菜品单价（如有加价）
    private String remark; // 备注（如“额外加2元”）
}