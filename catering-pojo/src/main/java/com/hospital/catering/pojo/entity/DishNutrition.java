package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@TableName("dish_nutrition")
public class DishNutrition {
    @TableId(type = IdType.AUTO)
    private Long id; // 营养ID

    @TableField("calories")
    private Integer calories; // 热量（千卡）

    @TableField("sugar_g")
    private BigDecimal sugarG; // 糖分（克）

    @TableField("salt_g")
    private BigDecimal saltG; // 盐分（克）

    @TableField("protein_g")
    private BigDecimal proteinG; // 蛋白质（克）

    @TableField("fat_g")
    private BigDecimal fatG; // 脂肪（克）
}