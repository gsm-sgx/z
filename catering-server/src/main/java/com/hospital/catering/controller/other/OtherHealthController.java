package com.hospital.catering.controller.other;

import com.hospital.catering.pojo.dto.doctor.UserHealthRestrictionDTO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

/**
 * 其他人员-健康管理接口
 * 负责其他人员修改自己的健康限制（过敏/饮食）
 */
@RestController
@RequestMapping("/other/user")
public interface OtherHealthController {

    /**
     * 修改自己健康限制（其他人员）
     * 功能：其他人员自主修改自己的过敏成分列表和饮食限制列表（支持新增/删除）
     * @param dto 健康限制修改参数（含自己的用户ID、过敏成分ID列表、饮食限制ID列表）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping("/health-restriction")
    ResponseVO<Void> updateOwnHealthRestriction(@Valid @RequestBody UserHealthRestrictionDTO dto);
}