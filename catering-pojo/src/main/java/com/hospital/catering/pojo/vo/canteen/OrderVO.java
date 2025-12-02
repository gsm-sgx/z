package com.hospital.catering.pojo.vo.canteen;

import com.hospital.catering.pojo.vo.common.UserAddressVO;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderVO {
    private String orderNo; // 订单编号
    private Long userId; // 用户ID
    private String userName; // 用户名
    private String phone; // 用户手机号
    private UserAddressVO address; // 收货地址信息
    private Integer orderType; // 订单类型：0-堂食，1-病房配送，2-到店取餐
    private String orderTypeDesc; // 订单类型描述
    private String takeMealNo; // 取餐编号（堂食/取餐专用）
    private BigDecimal totalAmount; // 订单总金额
    private BigDecimal paidAmount; // 实际支付金额
    private Integer paymentMethod; // 支付方式：0-微信，1-支付宝，2-现金，3-记账，4-医保
    private String paymentMethodDesc; // 支付方式描述
    private Integer paymentStatus; // 支付状态：0-未付，1-已付，2-部分退款，3-全额退款
    private String paymentStatusDesc; // 支付状态描述
    private Integer status; // 订单状态：0-待支付，1-已支付，2-制作中，3-待取餐/配送中，4-已完成，5-已取消，6-退款中，7-已退款
    private String statusDesc; // 订单状态描述
    private String userRemark; // 用户备注
    private LocalDateTime createTime; // 下单时间
    private LocalDateTime payTime; // 支付时间
    private LocalDateTime finishTime; // 完成时间
    private List<OrderItemVO> orderItemList; // 订单明细列表
    private List<OrderStatusLogVO> statusLogList; // 订单状态变更日志
}