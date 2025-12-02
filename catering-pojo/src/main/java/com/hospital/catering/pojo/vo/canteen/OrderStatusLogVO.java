package com.hospital.catering.pojo.vo.canteen;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class OrderStatusLogVO {
    private Long id; // 日志ID
    private String orderNo; // 订单号
    private Integer oldStatus; // 原状态
    private String oldStatusDesc; // 原状态描述
    private Integer newStatus; // 新状态
    private String newStatusDesc; // 新状态描述
    private String operator; // 操作人
    private String remark; // 备注
    private LocalDateTime createTime; // 变更时间
}