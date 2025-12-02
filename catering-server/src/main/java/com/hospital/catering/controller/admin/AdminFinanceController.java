package com.hospital.catering.controller.admin;

import com.hospital.catering.pojo.vo.admin.FinanceReportVO;
import com.hospital.catering.pojo.vo.admin.OrderSummaryVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * 管理员-报表管理接口
 * 负责营收报表查询和订单统计总结
 */
@RestController
@RequestMapping("/admin/finance")
public interface AdminFinanceController {

    /**
     * 查看营收报表（管理员）
     * 功能：按时间类型（日/月/年）查询指定时间段内的营收数据，含总订单数、总收入、平均客单价
     * @param timeType 时间类型（1-日，2-月，3-年，必填）
     * @param startDate 开始日期（yyyy-MM-dd，必填）
     * @param endDate 结束日期（yyyy-MM-dd，必填）
     * @return 营收报表列表VO（按时间维度分组统计）
     */
    @GetMapping("/report")
    ResponseVO<List<FinanceReportVO>> getFinanceReport(
            @RequestParam(required = true) Integer timeType,
            @RequestParam(required = true) String startDate,
            @RequestParam(required = true) String endDate
    );

    /**
     * 查看订单总结（管理员）
     * 功能：查询指定时间段内的订单统计数据，含总订单数、完成数、取消数、退款数及营收汇总
     * @param startDate 开始日期（yyyy-MM-dd，必填）
     * @param endDate 结束日期（yyyy-MM-dd，必填）
     * @return 订单总结VO（含各类统计指标及完成率）
     */
    @GetMapping("/order/summary")
    ResponseVO<OrderSummaryVO> getOrderSummary(
            @RequestParam(required = true) String startDate,
            @RequestParam(required = true) String endDate
    );
}