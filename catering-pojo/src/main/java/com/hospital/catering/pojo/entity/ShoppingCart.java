package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("shopping_cart")
public class ShoppingCart {
    @TableId(type = IdType.AUTO)
    private Long id; // 购物车主键ID

    @TableField("user_id")
    private Long userId; // 用户ID（外键，关联sys_user.id）

    @TableField("dish_id")
    private Long dishId; // 菜品ID（与setmeal_id互斥）

    @TableField("setmeal_id")
    private Long setmealId; // 套餐ID（与dish_id互斥）

    @TableField("name")
    private String name; // 商品名称快照

    @TableField("image_url")
    private String imageUrl; // 图片URL快照

    @TableField("price")
    private BigDecimal price; // 单价快照

    @TableField(value = "quantity", defaultValue = "1")
    private Integer quantity; // 数量

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 加入时间

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 最后更新时间
}