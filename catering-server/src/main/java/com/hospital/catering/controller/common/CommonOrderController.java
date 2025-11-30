package com.hospital.catering.controller.common;

import com.hospital.catering.pojo.dto.OrderCreateDTO;
import com.hospital.catering.pojo.vo.OrderVO;
import com.hospital.catering.pojo.vo.PageVO;
import com.hospital.catering.pojo.vo.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 通用-订单接口
 * 所有角色均可创建订单、查询订单详情及历史订单
 */
@RestController
@RequestMapping("/common/order")
public interface CommonOrderController {

    /**
     * 创建订单（通用）
     * 功能：所有角色将购物车选中商品提交为订单，支持选择收货地址、订单类型（堂食/配送/取餐）和备注
     * @param dto 订单创建参数（含收货地址ID、订单类型、购物车ID列表、备注）
     * @return 订单创建结果VO（含订单编号、支付金额、支付链接等）
     */
    @PostMapping("/create")
    ResponseVO<OrderVO> createOrder(@Valid @RequestBody OrderCreateDTO dto);

    /**
     * 查看订单详情（通用）
     * 功能：所有角色查询自己的指定订单详情，含订单状态、明细、支付信息、配送信息等
     * @param orderNo 订单编号（必填）
     * @return 订单详情VO
     */
    @GetMapping("/detail")
    ResponseVO<OrderVO> getOrderDetail(@RequestParam(required = true) String orderNo);

    /**
     * 查看历史订单（通用）
     * 功能：所有角色查询自己指定时间段内的历史订单，支持按订单状态筛选
     * @param status 订单状态（可选，枚举值：0-待支付，1-已支付，2-制作中，3-配送中，4-已完成等）
     * @param startDate 开始日期（yyyy-MM-dd，必填）
     * @param endDate 结束日期（yyyy-MM-dd，必填）
     * @param pageNum 页码（必填，默认1）
     * @param pageSize 每页条数（必填，默认10）
     * @return 分页历史订单列表VO（含订单核心信息、状态等）
     */
    @GetMapping("/list")
    ResponseVO<PageVO<OrderVO>> getOrderPage(
            @RequestParam(required = false) Integer status,
            @RequestParam(required = true) String startDate,
            @RequestParam(required = true) String endDate,
            @RequestParam(required = true, defaultValue = "1") Integer pageNum,
            @RequestParam(required = true, defaultValue = "10") Integer pageSize
    );
}