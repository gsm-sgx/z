package com.hospital.catering.controller.common;

import com.hospital.catering.pojo.dto.UserHealthRestrictionDTO;
import com.hospital.catering.pojo.vo.UserProfileVO;
import com.hospital.catering.pojo.vo.ResponseVO;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

/**
 * 通用-个人中心接口
 * 所有角色均可查看个人信息、添加健康限制
 */
@RestController
@RequestMapping("/common/user")
public interface CommonUserController {

    /**
     * 查看个人信息（通用）
     * 功能：所有角色查询自己的基本信息（姓名、手机号、角色等），患者额外返回床位信息，所有角色返回健康限制
     * @return 个人信息VO（含基本信息、床位信息（患者）、健康限制列表）
     */
    @GetMapping("/profile")
    ResponseVO<UserProfileVO> getUserProfile();

    /**
     * 添加健康限制（通用）
     * 功能：患者/其他人员添加自己的过敏成分列表和饮食限制列表（仅新增，不可修改已有限制）
     * @param dto 健康限制添加参数（含用户ID、过敏成分ID列表、饮食限制ID列表）
     * @return 操作结果（成功/失败信息）
     */
    @PostMapping("/health-restriction/add")
    ResponseVO<Void> addUserHealthRestriction(@Valid @RequestBody UserHealthRestrictionDTO dto);
}