package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_allergy")
public class UserAllergy {
    @TableId(type = IdType.AUTO)
    private Long id; // 主键ID（补充自增主键，原表无主键）

    @TableField("user_id")
    private Long userId; // 用户ID（外键，关联sys_user.id，级联删除）

    @TableField("ingredient_id")
    private Long ingredientId; // 过敏成分ID（外键，关联ingredient.id，禁止删除）

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 记录时间
}