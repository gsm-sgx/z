package com.hospital.catering.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hospital.catering.pojo.entity.SysUser;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * 系统用户Mapper（数据库交互）
 */
@Repository
public interface SysUserMapper extends BaseMapper<SysUser> {
    /**
     * 分页查询账号列表（支持多条件筛选）
     * @param page 分页对象
     * @param phone 手机号（模糊查询）
     * @param realName 真实姓名（模糊查询）
     * @param role 角色类型
     * @return 分页用户列表
     */
    IPage<SysUser> selectUserPage(
            Page<SysUser> page,
            @Param("phone") String phone,
            @Param("realName") String realName,
            @Param("role") Integer role
    );

    /**
     * 根据用户名（手机号）查询用户（判断账号是否已存在）
     * @param username 登录名（手机号）
     * @return 用户实体（不存在则返回null）
     */
    SysUser selectByUsername(@Param("username") String username);


    /**
     * 根据用户名或手机号查询用户
     * @param account 用户名/手机号
     * @return 用户实体（无则返回null）
     */
    SysUser selectByUsernameOrPhone(@Param("account") String account);
}