package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("food_order")
public class FoodOrder {
    @TableId(type = IdType.INPUT) // order_no为非自增主键，手动输入
    private String orderNo; // 订单编号

    @TableField("user_id")
    private Long userId; // 用户ID（外键，关联sys_user.id）

    @TableField("address_id")
    private Long addressId; // 收货地址ID（外键，关联user_address.id）

    @TableField("order_type")
    private Integer orderType; // 0-堂食，1-病房配送，2-到店取餐

    @TableField(value = "take_meal_no", unique = true)
    private String takeMealNo; // 取餐编号（堂食/取餐专用，唯一索引）

    @TableField("total_amount")
    private BigDecimal totalAmount; // 订单总金额

    @TableField("paid_amount")
    private BigDecimal paidAmount; // 实际支付金额

    @TableField("payment_method")
    private Integer paymentMethod; // 支付方式：0-微信支付，1-支付宝支付，2-现金支付，3-记账支付，4-医保支付

    @TableField(value = "payment_status", defaultValue = "0")
    private Integer paymentStatus; // 支付状态：0-未付，1-已付，2-部分退款，3-全额退款

    @TableField("transaction_no")
    private String transactionNo; // 第三方支付流水号（微信/支付宝必填）

    @TableField("pay_time")
    private LocalDateTime payTime; // 支付完成时间

    @TableField("user_remark")
    private String userRemark; // 用户临时备注（如"放护士站"）

    @TableField(value = "status", defaultValue = "0")
    private Integer status; // 订单状态：0-待支付，1-已支付，2-制作中，3-待取餐/配送中，4-已完成，5-已取消，6-退款中，7-已退款

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 下单时间

    @TableField("finish_time")
    private LocalDateTime finishTime; // 完成时间

    @TableField("cancel_time")
    private LocalDateTime cancelTime; // 取消时间

    @TableField(value = "user_location_type", defaultValue = "2")
    private Integer userLocationType; // 用户下单位置类型：1-院内（≤2km），2-远程（>2km）
}