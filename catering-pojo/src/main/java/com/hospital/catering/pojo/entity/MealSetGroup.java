package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("meal_set_group")
public class MealSetGroup {
    @TableId(type = IdType.AUTO)
    private Long id; // 可选组ID（自增主键）

    @TableField("setmeal_id")
    private Long setmealId; // 套餐ID（外键，关联meal_set.id，级联删除）

    @TableField("group_name")
    private String groupName; // 组名称（如"主食""配菜""饮品"）

    @TableField(value = "min_choose", defaultValue = "1")
    private Integer minChoose; // 最少选择数量（如1=至少选1个）

    @TableField(value = "max_choose", defaultValue = "1")
    private Integer maxChoose; // 最多选择数量（如1=最多选1个）

    @TableField(value = "sort_order", defaultValue = "0")
    private Integer sortOrder; // 组展示顺序（数字越小越靠前）

    @TableField("description")
    private String description; // 组描述（如"选择1种主食"）
}