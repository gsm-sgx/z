package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("after_sale_request")
public class AfterSaleRequest {
    @TableId(type = IdType.AUTO)
    private Long id; // 售后申请ID

    @TableField("order_no")
    private String orderNo; // 关联订单号（外键，关联food_order.order_no）

    @TableField("user_id")
    private Long userId; // 申请人用户ID（外键，关联sys_user.id）

    @TableField("type")
    private Integer type; // 售后类型：1-退款，2-退款+退货，3-换货，4-投诉建议

    @TableField(value = "status", defaultValue = "0")
    private Integer status; // 处理状态：0-待处理，1-已受理，2-处理中，3-已完成，4-已关闭，5-驳回

    @TableField(value = "amount", defaultValue = "0.00")
    private BigDecimal amount; // 申请退款金额（仅退款/退货时有效）

    @TableField("reason")
    private String reason; // 申请原因

    @TableField("description")
    private String description; // 详细描述（如问题照片说明、期望处理方式等）

    @TableField("operator_id")
    private Long operatorId; // 处理人ID（外键，关联sys_user.id，通常为客服或管理员）

    @TableField("process_notes")
    private String processNotes; // 处理备注

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 申请时间

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime; // 最后更新时间
}