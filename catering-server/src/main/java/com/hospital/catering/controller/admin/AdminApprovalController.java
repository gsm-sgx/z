package com.hospital.catering.controller.admin;

import com.hospital.catering.pojo.dto.canteen.DishApprovalQueryDTO;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.admin.DishApprovalVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 管理员-审批管理接口
 * 负责菜品/套餐的新增/修改审批及审批列表查询
 */
@RestController
@RequestMapping("/admin/dish/approval")
public interface AdminApprovalController {

    /**
     * 审批菜品/套餐（管理员）
     * 功能：管理员对食堂提交的菜品/套餐新增/修改申请进行审批，支持通过（1）或驳回（2）
     * @param dto 审批参数（含菜品/套餐ID、类型、审批状态）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping
    ResponseVO<Void> approveDishOrSet(@Valid @RequestBody DishApprovalQueryDTO dto);

    /**
     * 查询审批列表（管理员）
     * 功能：按审批状态（待审/通过/驳回）和类型（菜品/套餐）筛选，返回分页审批记录
     * @param status 审批状态（0-待审，1-通过，2-驳回，必填）
     * @param type 类型（1-菜品，2-套餐，可选）
     * @param pageNum 页码（必填，默认1）
     * @param pageSize 每页条数（必填，默认10）
     * @return 分页审批列表VO（含审批记录详情、提交人、审批时间等）
     */
    @GetMapping("/list")
    ResponseVO<PageVO<DishApprovalVO>> getApprovalPage(
            @RequestParam(required = true) Integer status,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = true, defaultValue = "1") Integer pageNum,
            @RequestParam(required = true, defaultValue = "10") Integer pageSize
    );
}