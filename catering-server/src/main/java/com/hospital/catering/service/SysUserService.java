package com.hospital.catering.service;

import com.hospital.catering.pojo.dto.admin.UserAccountDTO;
import com.hospital.catering.pojo.dto.admin.UserStatusDTO;
import com.hospital.catering.pojo.vo.common.PageVO;
import com.hospital.catering.pojo.vo.admin.UserAccountVO;

/**
 * 系统用户服务接口（账号管理核心逻辑）
 */
public interface SysUserService {
    /**
     * 创建角色账号（密码BCrypt加密）
     * @param dto 账号创建参数
     */
    void createUserAccount(UserAccountDTO dto);

    /**
     * 修改账号状态（启用/禁用）
     * @param dto 状态修改参数
     */
    void updateUserStatus(UserStatusDTO dto);

    /**
     * 分页查询账号列表（多条件筛选）
     * @param phone 手机号
     * @param realName 真实姓名
     * @param role 角色
     * @param pageNum 页码
     * @param pageSize 每页条数
     * @return 分页VO
     */
    PageVO<UserAccountVO> getUserAccountPage(String phone, String realName, Integer role, Integer pageNum, Integer pageSize);
}