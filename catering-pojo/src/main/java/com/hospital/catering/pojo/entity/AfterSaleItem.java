package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@TableName("after_sale_item")
public class AfterSaleItem {
    @TableId(type = IdType.AUTO)
    private Long id; // 售后明细ID

    @TableField("request_id")
    private Long requestId; // 售后申请ID（外键，关联after_sale_request.id，级联删除）

    @TableField("order_item_id")
    private Long orderItemId; // 原订单明细ID（外键，关联order_item.id，禁止删除）

    @TableField("dish_id")
    private Long dishId; // 菜品ID快照（与setmeal_id互斥）

    @TableField("setmeal_id")
    private Long setmealId; // 套餐ID快照（与dish_id互斥）

    @TableField("name")
    private String name; // 商品名称快照

    @TableField(value = "quantity", defaultValue = "1")
    private Integer quantity; // 申请售后数量

    @TableField("unit_price")
    private BigDecimal unitPrice; // 下单时单价快照
}