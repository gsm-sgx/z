package com.hospital.catering.controller.admin;

import com.hospital.catering.pojo.dto.admin.UserAccountDTO;
import com.hospital.catering.pojo.dto.admin.UserStatusDTO;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.admin.UserAccountVO;
import com.hospital.catering.pojo.vo.common.ResponseVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 管理员-账号管理接口
 * 负责医护人员、食堂、配送员账号的创建、状态管理及列表查询
 */
public interface AdminUserController { // 移除 @RestController 和 @RequestMapping

    /**
     * 新建角色账号（管理员）
     * 功能：管理员为医护人员（角色1）、食堂（角色2）、配送员（角色3）创建账号，初始密码需BCrypt加密存储
     * @param dto 账号创建参数（含登录名、密码、真实姓名、手机号、角色）
     * @return 操作结果（成功/失败信息，含初始账号信息）
     */
    @PostMapping("/admin/user/account") // 接口方法上指定完整路径（或在实现类统一指定）
    ResponseVO<Void> createUserAccount(@Valid @RequestBody UserAccountDTO dto);

    /**
     * 停用/启用账号（管理员）
     * 功能：管理员对已创建的账号进行启用（1）或禁用（0）操作，禁用后账号无法登录
     * @param dto 账号状态修改参数（含用户ID、目标状态）
     * @return 操作结果（成功/失败信息）
     */
    @PutMapping("/admin/user/status")
    ResponseVO<Void> updateUserStatus(@Valid @RequestBody UserStatusDTO dto);

    /**
     * 查询角色账号列表（管理员）
     * 功能：支持按手机号、真实姓名、角色类型筛选，返回分页账号列表（含账号状态、创建时间）
     * @param phone 手机号（模糊查询，可选）
     * @param realName 真实姓名（模糊查询，可选）
     * @param role 角色类型（1-医护人员，2-食堂，3-配送员，可选）
     * @param pageNum 页码（必填，默认1）
     * @param pageSize 每页条数（必填，默认10）
     * @return 分页账号列表VO（含总条数、总页数、当前页数据）
     */
    @GetMapping("/admin/user/list")
    ResponseVO<PageVO<UserAccountVO>> getUserAccountPage(
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String realName,
            @RequestParam(required = false) Integer role,
            @RequestParam(required = true, defaultValue = "1") Integer pageNum,
            @RequestParam(required = true, defaultValue = "10") Integer pageSize
    );
}