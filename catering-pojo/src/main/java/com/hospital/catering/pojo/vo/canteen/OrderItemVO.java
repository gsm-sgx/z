package com.hospital.catering.pojo.vo.canteen;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderItemVO {
    private Long id; // 明细ID
    private String orderNo; // 订单号
    private Long dishId; // 菜品ID（与套餐ID互斥）
    private Long setmealId; // 套餐ID（与菜品ID互斥）
    private String name; // 商品名称（菜品/套餐名）
    private String imageUrl; // 图片URL
    private BigDecimal priceAtOrder; // 下单时单价
    private Integer quantity; // 数量
    private BigDecimal subtotal; // 小计金额（单价×数量）
}