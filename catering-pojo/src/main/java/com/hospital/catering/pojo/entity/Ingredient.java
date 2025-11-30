package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("ingredient")
public class Ingredient {
    @TableId(type = IdType.AUTO)
    private Long id; // 成分ID

    @TableField(value = "name", unique = true)
    private String name; // 成分名称（唯一）

    @TableField("category")
    private String category; // 成分类别

    @TableField(value = "is_common_allergen", defaultValue = "0")
    private Integer isCommonAllergen; // 是否常见过敏源：1-是，0-否
}