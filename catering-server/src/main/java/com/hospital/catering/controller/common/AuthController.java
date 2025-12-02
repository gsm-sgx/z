package com.hospital.catering.controller.common;

import com.hospital.catering.common.exception.BusinessException;
import com.hospital.catering.common.result.ResponseVO;
import com.hospital.catering.pojo.dto.common.LoginDTO;
import com.hospital.catering.pojo.vo.common.LoginSuccessVO;
import com.hospital.catering.service.UserService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

/**
 * 认证控制器（登录、登出等通用接口）
 */
@RestController
@RequestMapping("/api/common/auth")
public class AuthController {

    @Resource
    private UserService userService;

    /**
     * 用户登录接口
     * @param loginDTO 登录入参（需通过参数校验）
     * @return 统一响应结果
     */
    @PostMapping("/login")
    public ResponseVO<LoginSuccessVO> login(@Validated @RequestBody LoginDTO loginDTO) {
        try {
            LoginSuccessVO loginResult = userService.login(loginDTO);
            return ResponseVO.success(loginResult);
        } catch (BusinessException e) {
            // 返回具体的业务失败原因
            return ResponseVO.fail(e.getCode(), e.getMessage());
        } catch (Exception e) {
            // 系统异常
            return ResponseVO.fail(500, "登录失败，请联系管理员");
        }
    }

    /**
     * 用户登出接口
     * @param token 登录时获取的Token（从请求头Authorization获取）
     * @return 统一响应结果
     */
    @PostMapping("/logout")
    public ResponseVO<Void> logout(@RequestHeader("Authorization") String token) {
        try {
            userService.logout(token);
            return ResponseVO.success("登出成功");
        } catch (BusinessException e) {
            // 返回具体的业务失败原因
            return ResponseVO.fail(e.getCode(), e.getMessage());
        } catch (Exception e) {
            // 系统异常
            return ResponseVO.fail(500, "登出失败，请联系管理员");
        }
    }
}