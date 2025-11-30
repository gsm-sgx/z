package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("order_status_log")
public class OrderStatusLog {
    @TableId(type = IdType.AUTO)
    private Long id; // 日志ID

    @TableField("order_no")
    private String orderNo; // 订单号（外键，关联food_order.order_no）

    @TableField("old_status")
    private Integer oldStatus; // 原状态

    @TableField("new_status")
    private Integer newStatus; // 新状态（与food_order.status枚举一致）

    @TableField("operator")
    private String operator; // 操作人

    @TableField("remark")
    private String remark; // 备注

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime; // 变更时间
}