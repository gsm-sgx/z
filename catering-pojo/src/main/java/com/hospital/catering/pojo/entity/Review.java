package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("review")
public class Review {
    @TableId(type = IdType.AUTO)
    private Long id; // 评价ID

    @TableField("order_no")
    private String orderNo; // 订单号（外键，关联food_order.order_no）

    @TableField("user_id")
    private Long userId; // 评价用户ID（外键，关联sys_user.id）

    @TableField("dish_id")
    private Long dishId; // 菜品ID（与setmeal_id互斥）

    @TableField("setmeal_id")
    private Long setmealId; // 套餐ID（与dish_id互斥）

    @TableField("rating")
    private Integer rating; // 评分（1~5）

    @TableField("comment")
    private String comment; // 评论内容

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 评价时间
}