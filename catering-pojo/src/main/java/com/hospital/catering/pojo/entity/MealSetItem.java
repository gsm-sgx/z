package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("meal_set_item")
public class MealSetItem {
    @TableId(type = IdType.AUTO)
    private Long id; // 明细ID

    @TableField("setmeal_id")
    private Long setmealId; // 套餐ID（外键，关联meal_set.id，级联删除）

    @TableField("dish_id")
    private Long dishId; // 菜品ID（外键，关联dish.id，禁止删除）

    @TableField(value = "quantity", defaultValue = "1")
    private Integer quantity; // 份数（固定菜品数量，如1份例汤）
}