package com.hospital.catering.controller.canteen;

import com.hospital.catering.pojo.dto.common.OrderOperationDTO;
import com.hospital.catering.pojo.vo.canteen.OrderVO;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 配送员-订单管理接口
 * 负责配送员订单的接受、送达及配送记录查询
 */
@RestController
@RequestMapping("/delivery/order")
public interface DeliveryOrderController {

    /**
     * 接受配送订单（配送员）
     * 功能：配送员接收食堂已出餐的订单，将订单状态更新为“配送中”
     * @param dto 订单操作参数（含订单编号）
     * @return 操作结果（成功/失败信息）
     */
    @PostMapping("/accept")
    ResponseVO<Void> acceptDeliveryOrder(@Valid @RequestBody OrderOperationDTO dto);

    /**
     * 订单送达（配送员）
     * 功能：配送员将订单送达用户后，将订单状态更新为“已完成”
     * @param dto 订单操作参数（含订单编号）
     * @return 操作结果（成功/失败信息）
     */
    @PostMapping("/complete")
    ResponseVO<Void> completeDeliveryOrder(@Valid @RequestBody OrderOperationDTO dto);

    /**
     * 查看配送记录（配送员）
     * 功能：配送员查询指定时间段内自己的配送订单，支持按状态（配送中/已完成）筛选
     * @param status 订单状态（2-配送中，3-已完成，可选）
     * @param startDate 开始日期（yyyy-MM-dd，必填）
     * @param endDate 结束日期（yyyy-MM-dd，必填）
     * @param pageNum 页码（必填，默认1）
     * @param pageSize 每页条数（必填，默认10）
     * @return 分页配送订单列表VO（含订单详情、配送地址等）
     */
    @GetMapping("/list")
    ResponseVO<PageVO<OrderVO>> getDeliveryOrderPage(
            @RequestParam(required = false) Integer status,
            @RequestParam(required = true) String startDate,
            @RequestParam(required = true) String endDate,
            @RequestParam(required = true, defaultValue = "1") Integer pageNum,
            @RequestParam(required = true, defaultValue = "10") Integer pageSize
    );

    /**
     * 查看订单详情（配送员）
     * 功能：配送员查询指定订单的详细信息，含用户地址、订单明细、配送要求等
     * @param orderNo 订单编号（必填）
     * @return 订单详情VO
     */
    @GetMapping("/detail")
    ResponseVO<OrderVO> getDeliveryOrderDetail(@RequestParam(required = true) String orderNo);
}