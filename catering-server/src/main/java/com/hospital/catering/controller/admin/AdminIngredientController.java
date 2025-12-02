package com.hospital.catering.controller.admin;

import com.hospital.catering.pojo.dto.admin.IngredientDTO;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.common.IngredientVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 管理员-成分管理接口
 * 负责食材成分的新增、修改、查询、删除及分页列表查询
 */
@RestController
@RequestMapping("/admin/ingredient")
public interface AdminIngredientController {

    /**
     * 新增成分（管理员）
     * 功能：管理员新增食材成分，需保证名称唯一，支持设置成分类别和是否为常见过敏源
     * @param dto 成分新增参数（含名称、类别、是否过敏源等）
     * @return 操作结果（成功/失败信息）
     */
    @PostMapping
    ResponseVO<Void> addIngredient(@Valid @RequestBody IngredientDTO dto);

    /**
     * 修改成分（管理员）
     * 功能：管理员修改已有成分的名称、类别、过敏源状态等信息，名称仍需保持唯一
     * @param dto 成分修改参数（含成分ID、待修改字段）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping
    ResponseVO<Void> updateIngredient(@Valid @RequestBody IngredientDTO dto);

    /**
     * 查询成分详情（管理员）
     * 功能：根据成分ID查询完整信息，含成分名称、类别、过敏源状态及描述
     * @param id 成分ID
     * @return 成分详情VO
     */
    @GetMapping("/{id}")
    ResponseVO<IngredientVO> getIngredientDetail(@PathVariable Long id);

    /**
     * 删除成分（管理员）
     * 功能：管理员删除未被菜品关联的成分，若成分已关联菜品则删除失败
     * @param id 成分ID
     * @return 操作结果（成功/失败信息）
     */
    @DeleteMapping("/{id}")
    ResponseVO<Void> deleteIngredient(@PathVariable Long id);

    /**
     * 分页查询成分列表（管理员）
     * 功能：支持按成分名称模糊查询、类别精确查询、是否过敏源筛选，返回分页结果
     * @param name 成分名称（模糊查询，可选）
     * @param category 成分类别（可选）
     * @param isCommonAllergen 是否常见过敏源（0-否，1-是，可选）
     * @param pageNum 页码（必填，默认1）
     * @param pageSize 每页条数（必填，默认10）
     * @return 分页成分列表VO（含总条数、总页数、当前页数据）
     */
    @GetMapping("/list")
    ResponseVO<PageVO<IngredientVO>> getIngredientPage(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Integer isCommonAllergen,
            @RequestParam(required = true, defaultValue = "1") Integer pageNum,
            @RequestParam(required = true, defaultValue = "10") Integer pageSize
    );
}