package com.hospital.catering.controller.canteen;

import com.hospital.catering.pojo.dto.canteen.MealSetDTO;
import com.hospital.catering.pojo.dto.canteen.MealSetStatusDTO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 食堂-套餐管理接口
 * 负责套餐的新增、修改、上下架操作
 */
@RestController
@RequestMapping("/canteen/meal-set")
public interface CanteenMealSetController {

    /**
     * 新增套餐（食堂）
     * 功能：食堂新增套餐信息，含名称、分类、价格、描述、健康标签等，提交后进入管理员审批流程
     * @param dto 套餐新增参数（含套餐基本信息、分类ID、价格等）
     * @return 操作结果（成功/失败信息，含套餐提交审批ID）
     */
    @PostMapping
    ResponseVO<Void> addMealSet(@Valid @RequestBody MealSetDTO dto);

    /**
     * 修改套餐（食堂）
     * 功能：食堂修改已有套餐的信息（名称、价格、描述等），修改后需重新提交管理员审批
     * @param dto 套餐修改参数（含套餐ID、待修改字段）
     * @return 操作结果（成功/失败信息，含套餐重新提交审批ID）
     */
    @PutMapping
    ResponseVO<Void> updateMealSet(@Valid @RequestBody MealSetDTO dto);

    /**
     * 上下架套餐（食堂）
     * 功能：食堂对已通过管理员审批的套餐进行上架（1）或下架（0）操作，下架后用户无法下单
     * @param dto 套餐上下架参数（含套餐ID、目标状态）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping("/status")
    ResponseVO<Void> updateMealSetStatus(@Valid @RequestBody MealSetStatusDTO dto);
}