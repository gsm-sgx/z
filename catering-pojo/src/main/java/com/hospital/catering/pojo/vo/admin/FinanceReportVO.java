package com.hospital.catering.pojo.vo.admin;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class FinanceReportVO {
    private LocalDate date; // 统计日期（日/月/年）
    private Integer totalOrders; // 总订单数
    private BigDecimal totalRevenue; // 总收入
    private BigDecimal avgOrderAmount; // 平均客单价
    private Integer totalUsers; // 下单用户数
}