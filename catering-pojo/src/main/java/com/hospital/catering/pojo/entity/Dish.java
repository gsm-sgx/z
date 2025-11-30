package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("dish")
public class Dish {
    @TableId(type = IdType.AUTO)
    private Long id; // 菜品ID

    @TableField("name")
    private String name; // 菜品名称

    @TableField("category_id")
    private Long categoryId; // 分类ID（外键，关联dish_category.id）

    @TableField("price")
    private BigDecimal price; // 单价

    @TableField("image_url")
    private String imageUrl; // 图片URL

    @TableField("description")
    private String description; // 描述

    @TableField("nutrition_info_id")
    private Long nutritionInfoId; // 营养信息ID（外键，关联dish_nutrition.id）

    @TableField("tags")
    private String tags; // 辅助标签

    @TableField(value = "is_available", defaultValue = "1")
    private Integer isAvailable; // 是否上架：1-是，0-否

    @TableField(value = "approval_status", defaultValue = "0")
    private Integer approvalStatus; // 审批状态：0-待审，1-通过，2-驳回

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 更新时间

    @TableField("create_user_id")
    private Long createUserId; // 创建人ID（外键，关联sys_user.id）

    @TableField("update_user_id")
    private Long updateUserId; // 更新人ID（外键，关联sys_user.id）

    @TableField("avg_rating")
    private BigDecimal avgRating; // 平均评分（1~5，默认NULL，定时更新）

    @TableField(value = "rating_count", defaultValue = "0")
    private Integer ratingCount; // 评分次数（默认0）
}