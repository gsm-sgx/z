package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("order_item")
public class OrderItem {
    @TableId(type = IdType.AUTO)
    private Long id; // 明细ID

    @TableField("order_no")
    private String orderNo; // 订单号（外键，关联food_order.order_no）

    @TableField("dish_id")
    private Long dishId; // 菜品ID（与setmeal_id互斥）

    @TableField("setmeal_id")
    private Long setmealId; // 套餐ID（与dish_id互斥）

    @TableField("dish_name")
    private String dishName; // 名称快照

    @TableField("image_url")
    private String imageUrl; // 图片快照

    @TableField("price_at_order")
    private BigDecimal priceAtOrder; // 下单时单价

    @TableField(value = "quantity", defaultValue = "1")
    private Integer quantity; // 数量

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 创建时间
}