package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("dish_ingredient")
public class DishIngredient {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键ID（补充自增主键，原表无主键）

    @TableField("dish_id")
    private Long dishId; // 菜品ID（外键，关联dish.id，级联删除）

    @TableField("ingredient_id")
    private Long ingredientId; // 成分ID（外键，关联ingredient.id，禁止删除）

    @TableField("quantity_desc")
    private String quantityDesc; // 用量描述
}