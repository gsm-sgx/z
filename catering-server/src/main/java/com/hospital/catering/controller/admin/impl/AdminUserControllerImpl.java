package com.hospital.catering.controller.admin.impl;

import com.hospital.catering.controller.admin.AdminUserController;
import com.hospital.catering.pojo.dto.admin.UserAccountDTO;
import com.hospital.catering.pojo.dto.admin.UserStatusDTO;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.admin.UserAccountVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import com.hospital.catering.service.SysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 管理员-账号管理接口实现类（Spring 实际处理请求的Bean）
 */
@RestController // 加在实现类上，标识为控制器Bean
@Tag(name = "管理员-账号管理", description = "医护人员、食堂、配送员账号管理接口")
public class AdminUserControllerImpl implements AdminUserController {

    @Resource
    private SysUserService sysUserService;

    @Override
    @Operation(summary = "创建角色账号", description = "支持创建医护人员、食堂、配送员账号，初始密码自动BCrypt加密")
    public ResponseVO<Void> createUserAccount(@Valid UserAccountDTO dto) {
        try {
            sysUserService.createUserAccount(dto);
            return ResponseVO.success();
        } catch (IllegalArgumentException e) {
            return ResponseVO.fail(400, e.getMessage());
        } catch (Exception e) {
            return ResponseVO.fail("账号创建失败，请联系管理员");
        }
    }

    @Override
    @Operation(summary = "修改账号状态", description = "启用（1）或禁用（0）账号，禁用后无法登录")
    public ResponseVO<Void> updateUserStatus(@Valid UserStatusDTO dto) {
        try {
            sysUserService.updateUserStatus(dto);
            return ResponseVO.success();
        } catch (IllegalArgumentException e) {
            return ResponseVO.fail(400, e.getMessage());
        } catch (Exception e) {
            return ResponseVO.fail("账号状态修改失败，请联系管理员");
        }
    }

    @Override
    @Operation(summary = "分页查询账号列表", description = "支持按手机号、真实姓名、角色筛选，返回分页数据")
    public ResponseVO<PageVO<UserAccountVO>> getUserAccountPage(
            String phone, String realName, Integer role, Integer pageNum, Integer pageSize
    ) {
        try {
            PageVO<UserAccountVO> pageVO = sysUserService.getUserAccountPage(phone, realName, role, pageNum, pageSize);
            return ResponseVO.success(pageVO);
        } catch (Exception e) {
            return ResponseVO.fail("账号列表查询失败，请联系管理员");
        }
    }
}