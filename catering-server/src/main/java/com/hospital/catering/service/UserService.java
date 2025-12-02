package com.hospital.catering.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hospital.catering.pojo.dto.common.LoginDTO;
import com.hospital.catering.pojo.entity.SysUser;
import com.hospital.catering.pojo.vo.common.LoginSuccessVO;

/**
 * 用户服务接口
 */
public interface UserService extends IService<SysUser> {

    /**
     * 用户登录（支持账号/手机号+密码）
     * @param loginDTO 登录入参
     * @return 登录成功结果（含用户信息+Token）
     */
    LoginSuccessVO login(LoginDTO loginDTO);
    /**
     * 用户登出（删除Redis中的Token）
     * @param token 登录时获取的Token
     */
    void logout(String token);
}