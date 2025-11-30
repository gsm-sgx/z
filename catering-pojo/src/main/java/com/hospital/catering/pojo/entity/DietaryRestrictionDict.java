package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("dietary_restriction_dict")
public class DietaryRestrictionDict {
    @TableId(type = IdType.AUTO)
    private Long id; // 限制ID

    @TableField(value = "name", unique = true)
    private String name; // 限制名称（如"低糖""低盐""低脂""无麸质"，唯一）

    @TableField("description")
    private String description; // 限制描述（如"每日糖摄入 < 25g"）
}