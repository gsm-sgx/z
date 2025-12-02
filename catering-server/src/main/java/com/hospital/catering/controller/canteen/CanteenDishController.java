package com.hospital.catering.controller.canteen;

import com.hospital.catering.pojo.dto.canteen.DishDTO;
import com.hospital.catering.pojo.dto.canteen.DishStatusDTO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 食堂-菜品管理接口
 * 负责菜品的新增、修改、上下架操作
 */
@RestController
@RequestMapping("/canteen/dish")
public interface CanteenDishController {

    /**
     * 新增菜品（食堂）
     * 功能：食堂新增菜品信息，含名称、分类、价格、成分、营养信息等，提交后进入管理员审批流程
     * @param dto 菜品新增参数（含菜品基本信息、成分ID列表、营养信息ID等）
     * @return 操作结果（成功/失败信息，含菜品提交审批ID）
     */
    @PostMapping
    ResponseVO<Void> addDish(@Valid @RequestBody DishDTO dto);

    /**
     * 修改菜品（食堂）
     * 功能：食堂修改已有菜品的信息（名称、价格、成分等），修改后需重新提交管理员审批
     * @param dto 菜品修改参数（含菜品ID、待修改字段）
     * @return 操作结果（成功/失败信息，含菜品重新提交审批ID）
     */
    @PutMapping
    ResponseVO<Void> updateDish(@Valid @RequestBody DishDTO dto);

    /**
     * 上下架菜品（食堂）
     * 功能：食堂对已通过管理员审批的菜品进行上架（1）或下架（0）操作，下架后用户无法下单
     * @param dto 菜品上下架参数（含菜品ID、目标状态）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping("/status")
    ResponseVO<Void> updateDishStatus(@Valid @RequestBody DishStatusDTO dto);
}