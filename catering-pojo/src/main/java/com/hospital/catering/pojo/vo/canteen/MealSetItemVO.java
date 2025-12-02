package com.hospital.catering.pojo.vo.canteen;

import lombok.Data;

@Data
public class MealSetItemVO {
    private Long id; // 明细ID
    private Long dishId; // 菜品ID
    private String dishName; // 菜品名称
    private String imageUrl; // 菜品图片
    private Integer quantity; // 份数
}