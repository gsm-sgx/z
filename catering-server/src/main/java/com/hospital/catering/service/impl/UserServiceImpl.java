package com.hospital.catering.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hospital.catering.common.constant.RedisConstant;
import com.hospital.catering.common.exception.BusinessException;
import com.hospital.catering.common.util.RedisUtil;
import com.hospital.catering.common.util.TokenUtils;
import com.hospital.catering.pojo.dto.common.LoginDTO;
import com.hospital.catering.pojo.entity.SysUser;
import com.hospital.catering.pojo.vo.common.LoginSuccessVO;
import com.hospital.catering.mapper.SysUserMapper;
import com.hospital.catering.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements UserService {

    @Resource
    private SysUserMapper sysUserMapper;

    @Resource
    private RedisUtil redisUtil;

    /**
     * BCrypt密码加密器（用于验证加密后的密码）
     */
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public LoginSuccessVO login(LoginDTO loginDTO) {
        // 1. 校验入参（已通过@NotBlank注解校验，此处可补充复杂校验）
        String account = loginDTO.getAccount().trim();
        String password = loginDTO.getPassword().trim();

        // 2. 根据账号/手机号查询用户
        SysUser user = sysUserMapper.selectByUsernameOrPhone(account);
        if (user == null) {
            throw new RuntimeException("账号或密码错误");
        }

        // 3. 校验账号状态（是否禁用）
        if (user.getStatus() != 1) {
            throw new RuntimeException("账号已被禁用，请联系管理员");
        }

        // 4. 校验密码（BCrypt加密验证，无需解密存储的密码）
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("账号或密码错误");
        }

        // 5. 生成Token
        String token = TokenUtils.generateTokenWithUserId(user.getId());

        // 6. 存储Token到Redis（30分钟过期）
        String redisKey = RedisConstant.LOGIN_TOKEN_PREFIX + token;
        redisUtil.setEx(redisKey, user.getId(), RedisConstant.TOKEN_EXPIRE_MINUTES, java.util.concurrent.TimeUnit.MINUTES);

        // 7. 组装返回结果
        LoginSuccessVO successVO = new LoginSuccessVO();
        successVO.setId(user.getId());
        successVO.setUsername(user.getUsername());
        successVO.setRealName(user.getRealName());
        successVO.setPhone(user.getPhone());
        successVO.setRole(user.getRole());
        successVO.setToken(token);
        // 计算过期时间（当前时间+30分钟）
        successVO.setExpireTime(LocalDateTime.now().plus(RedisConstant.TOKEN_EXPIRE_MINUTES, ChronoUnit.MINUTES));

        return successVO;
    }
    @Override
    public void logout(String token) {
        // 1. 校验Token是否为空
        if (token == null || token.trim().isEmpty()) {
            throw new BusinessException("Token不能为空");
        }

        // 2. 解析Token中的用户ID（验证Token格式有效性）
        Long userId = TokenUtils.parseUserIdFromToken(token);
        if (userId == null) {
            throw new BusinessException("无效的Token格式");
        }

        // 3. 构建Redis中的存储键
        String redisKey = RedisConstant.LOGIN_TOKEN_PREFIX + token;

        // 4. 校验Token是否存在于Redis（防止重复登出）
        if (!redisUtil.hasKey(redisKey)) {
            throw new BusinessException("Token已失效或未登录");
        }

        // 5. 删除Redis中的Token（登出核心操作）
        boolean deleteSuccess = redisUtil.delete(redisKey);
        if (!deleteSuccess) {
            throw new BusinessException("登出失败，请稍后重试");
        }
    }
}