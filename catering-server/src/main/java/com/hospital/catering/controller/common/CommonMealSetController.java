package com.hospital.catering.controller.common;

import com.hospital.catering.pojo.vo.canteen.MealSetVO;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 通用-套餐查询接口
 * 所有角色均可查询已上架的套餐列表
 */
@RestController
@RequestMapping("/common/meal-set")
public interface CommonMealSetController {

    /**
     * 查询套餐列表（通用）
     * 功能：所有角色查询已上架的套餐列表，支持按分类ID和套餐名称关键词筛选，返回分页结果
     * @param categoryId 分类ID（可选）
     * @param keyword 套餐名称关键词（模糊查询，可选）
     * @param pageNum 页码（必填，默认1）
     * @param pageSize 每页条数（必填，默认10）
     * @return 分页套餐列表VO（含套餐详情、可选组、固定菜品等）
     */
    @GetMapping("/list")
    ResponseVO<PageVO<MealSetVO>> getMealSetPage(
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = true, defaultValue = "1") Integer pageNum,
            @RequestParam(required = true, defaultValue = "10") Integer pageSize
    );
}