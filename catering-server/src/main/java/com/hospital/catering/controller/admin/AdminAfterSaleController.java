package com.hospital.catering.controller.admin;

import com.hospital.catering.pojo.dto.canteen.AfterSaleApprovalDTO;
import com.hospital.catering.pojo.vo.admin.AfterSaleApprovalVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

/**
 * 管理员-售后管理接口
 * 负责用户退餐申请的审批处理
 */
@RestController
@RequestMapping("/admin/after-sale/approval")
public interface AdminAfterSaleController {

    /**
     * 审批退餐申请（管理员）
     * 功能：管理员对用户提交的退餐申请进行审批，支持同意（1）或拒绝（2），拒绝需填写驳回原因
     * @param dto 退餐审批参数（含退餐申请ID、审批结果、驳回原因）
     * @return 审批结果VO（含审批状态、操作人、审批时间）
     */
    @PutMapping
    ResponseVO<AfterSaleApprovalVO> approveAfterSale(@Valid @RequestBody AfterSaleApprovalDTO dto);
}