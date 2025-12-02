package com.hospital.catering.controller.canteen;

import com.hospital.catering.pojo.dto.common.OrderOperationDTO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

/**
 * 食堂-订单管理接口
 * 负责食堂订单的接受和出餐操作
 */
@RestController
@RequestMapping("/canteen/order")
public interface CanteenOrderController {

    /**
     * 接受订单（食堂）
     * 功能：食堂接收用户已支付的订单，将订单状态更新为“制作中”，开始准备食材制作
     * @param dto 订单操作参数（含订单编号）
     * @return 操作结果（成功/失败信息）
     */
    @PostMapping("/accept")
    ResponseVO<Void> acceptOrder(@Valid @RequestBody OrderOperationDTO dto);

    /**
     * 完成出餐（食堂）
     * 功能：食堂完成订单制作后，将订单状态更新为“待配送”，等待配送员接单
     * @param dto 订单操作参数（含订单编号）
     * @return 操作结果（成功/失败信息）
     */
    @PostMapping("/complete")
    ResponseVO<Void> completeMeal(@Valid @RequestBody OrderOperationDTO dto);
}