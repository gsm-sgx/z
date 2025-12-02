package com.hospital.catering.controller.doctor;

import com.hospital.catering.pojo.dto.admin.DietaryRestrictionDTO;
import com.hospital.catering.pojo.dto.doctor.UserHealthRestrictionDTO;
import com.hospital.catering.pojo.vo.common.DietaryRestrictionVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 医护人员-健康管理接口
 * 负责饮食限制类型新增及用户健康限制（过敏/饮食）修改
 */
@RestController
@RequestMapping("/doctor")
public interface DoctorHealthController {

    /**
     * 新增饮食限制（医护人员）
     * 功能：医护人员新增饮食限制类型（如“低糖”“低盐”），供患者关联使用
     * @param dto 饮食限制新增参数（含限制名称、描述）
     * @return 饮食限制VO（含限制ID、名称、描述）
     */
    @PostMapping("/dietary-restriction")
    ResponseVO<DietaryRestrictionVO> addDietaryRestriction(@Valid @RequestBody DietaryRestrictionDTO dto);

    /**
     * 修改用户健康限制（医护人员）
     * 功能：医护人员修改患者或自己的过敏成分列表、饮食限制列表（支持新增/删除）
     * @param dto 健康限制修改参数（含用户ID、过敏成分ID列表、饮食限制ID列表）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping("/user/health-restriction")
    ResponseVO<Void> updateUserHealthRestriction(@Valid @RequestBody UserHealthRestrictionDTO dto);
}