package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("dish_category")
public class DishCategory {
    @TableId(type = IdType.AUTO)
    private Long id; // 分类ID（自增主键）

    @TableField(value = "name", unique = true)
    private String name; // 分类名称（唯一）

    @TableField(value = "sort_order", defaultValue = "0")
    private Integer sortOrder; // 排序权重（数字越小越靠前）

    @TableField("description")
    private String description; // 分类描述
}