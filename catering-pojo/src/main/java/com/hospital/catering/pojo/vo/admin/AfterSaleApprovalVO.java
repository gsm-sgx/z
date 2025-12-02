package com.hospital.catering.pojo.vo.admin;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AfterSaleApprovalVO {
    private Long afterSaleId; // 退餐申请ID
    private String orderNo; // 关联订单号
    private String userName; // 申请人姓名
    private Integer type; // 售后类型：1-退款，2-退款+退货，3-换货，4-投诉建议
    private String typeDesc; // 售后类型描述
    private BigDecimal amount; // 申请退款金额
    private Integer status; // 审批状态：1-同意，2-拒绝
    private String statusDesc; // 审批状态描述
    private String rejectReason; // 驳回原因（拒绝时返回）
    private String operatorName; // 审批人姓名
    private LocalDateTime approveTime; // 审批时间
}