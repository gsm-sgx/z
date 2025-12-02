package com.hospital.catering.pojo.vo.admin;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderSummaryVO {
    private Integer totalOrders; // 总订单数
    private Integer completedOrders; // 已完成订单数
    private Integer cancelledOrders; // 已取消订单数
    private Integer refundedOrders; // 已退款订单数
    private BigDecimal totalRevenue; // 总营收
    private BigDecimal refundAmount; // 退款总金额
    private BigDecimal completionRate; // 订单完成率（%）
}