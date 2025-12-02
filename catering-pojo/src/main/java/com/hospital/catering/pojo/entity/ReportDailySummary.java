package com.hospital.catering.pojo.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@TableName("report_daily_summary")
public class ReportDailySummary {
    @TableId(type = IdType.INPUT)
    private LocalDate statDate; // 统计日期（主键）
    private Integer totalOrders; // 总订单数（默认0）
    private Integer totalUsers; // 下单用户数（默认0）
    private BigDecimal totalRevenue; // 总收入（默认0.00）
    private BigDecimal avgRating; // 平均评分
    private Long topDishId; // 热销菜品ID（快照）
    private String topDishName; // 热销菜品名
    private Integer diabeticOrderCnt; // 糖尿病相关订单数（默认0）
}