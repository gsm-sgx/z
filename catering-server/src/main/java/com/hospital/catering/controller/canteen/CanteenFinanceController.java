package com.hospital.catering.controller.canteen;

import com.hospital.catering.pojo.vo.admin.FinanceReportVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * 食堂-营收管理接口
 * 负责食堂查询自己的营收情况
 */
@RestController
@RequestMapping("/canteen/finance")
public interface CanteenFinanceController {

    /**
     * 查看食堂营收（食堂）
     * 功能：食堂查询指定时间段内自己的营收数据，含总订单数、总收入、平均客单价
     * @param startDate 开始日期（yyyy-MM-dd，必填）
     * @param endDate 结束日期（yyyy-MM-dd，必填）
     * @return 营收报表列表VO（按日期分组统计）
     */
    @GetMapping("/report")
    ResponseVO<List<FinanceReportVO>> getCanteenFinanceReport(
            @RequestParam(required = true) String startDate,
            @RequestParam(required = true) String endDate
    );
}