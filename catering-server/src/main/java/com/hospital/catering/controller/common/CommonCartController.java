package com.hospital.catering.controller.common;

import com.hospital.catering.pojo.dto.CartAddDTO;
import com.hospital.catering.pojo.vo.ResponseVO;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

/**
 * 通用-购物车接口
 * 所有角色均可将菜品/套餐加入购物车
 */
@RestController
@RequestMapping("/common/cart")
public interface CommonCartController {

    /**
     * 加入购物车（通用）
     * 功能：所有角色将指定菜品或套餐加入自己的购物车，支持设置购买数量（至少1份）
     * @param dto 加入购物车参数（含菜品ID/套餐ID二选一、数量）
     * @return 操作结果（成功/失败信息，含购物车当前总数）
     */
    @PostMapping("/add")
    ResponseVO<Void> addToCart(@Valid @RequestBody CartAddDTO dto);
}