package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("meal_set_group_item")
public class MealSetGroupItem {
    @TableId(type = IdType.AUTO)
    private Long id; // 组明细ID（自增主键）

    @TableField("group_id")
    private Long groupId; // 可选组ID（外键，关联meal_set_group.id，级联删除）

    @TableField("dish_id")
    private Long dishId; // 菜品ID（外键，关联dish.id，禁止删除）

    @TableField(value = "sort_order", defaultValue = "0")
    private Integer sortOrder; // 菜品在组内展示顺序（数字越小越靠前）

    @TableField("remark")
    private String remark; // 备注（如"额外加2元""无糖"）
}