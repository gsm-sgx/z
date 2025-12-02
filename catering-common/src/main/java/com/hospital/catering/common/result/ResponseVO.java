package com.hospital.catering.common.result;

import lombok.Data;

/**
 * 全局统一返回结果
 */
@Data
public class ResponseVO<T> {
    // ===================== 状态码常量（统一管理，避免硬编码）=====================
    public static final Integer SUCCESS_CODE = 200;       // 成功
    public static final Integer PARAM_ERROR_CODE = 400;   // 参数错误
    public static final Integer NO_AUTH_CODE = 403;       // 权限不足
    public static final Integer NOT_FOUND_CODE = 404;     // 资源不存在
    public static final Integer SYSTEM_ERROR_CODE = 500;  // 系统错误

    // ===================== 响应字段 =====================
    private Integer code;  // 状态码
    private String msg;    // 提示信息
    private T data;        // 返回数据

    // ===================== 私有构造方法（强制使用静态工厂方法）=====================
    private ResponseVO(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // ===================== 成功响应（扩展灵活度）=====================
    /**
     * 成功响应（无数据，默认提示）
     */
    public static <T> ResponseVO<T> success() {
        return new ResponseVO<>(SUCCESS_CODE, "操作成功", null);
    }

    /**
     * 成功响应（带数据，默认提示）
     */
    public static <T> ResponseVO<T> success(T data) {
        return new ResponseVO<>(SUCCESS_CODE, "操作成功", data);
    }

    /**
     * 成功响应（带数据+自定义提示）
     * 场景：如登录成功提示"登录成功"，登出提示"登出成功"，而非统一的"操作成功"
     */
    public static <T> ResponseVO<T> success(String msg, T data) {
        return new ResponseVO<>(SUCCESS_CODE, msg, data);
    }

    /**
     * 成功响应（无数据+自定义提示）
     * 场景：如登出、删除操作，不需要返回数据，但需要自定义提示
     */
    public static <T> ResponseVO<T> successMsg(String msg) {
        return new ResponseVO<>(SUCCESS_CODE, msg, null);
    }

    // ===================== 失败响应（细分场景，更精准）=====================
    /**
     * 系统错误（默认提示）
     */
    public static <T> ResponseVO<T> fail() {
        return new ResponseVO<>(SYSTEM_ERROR_CODE, "系统繁忙，请稍后重试", null);
    }

    /**
     * 系统错误（自定义提示）
     */
    public static <T> ResponseVO<T> fail(String msg) {
        return new ResponseVO<>(SYSTEM_ERROR_CODE, msg, null);
    }

    /**
     * 自定义状态码+提示（最灵活）
     * 场景：参数错误、权限不足、资源不存在等
     */
    public static <T> ResponseVO<T> fail(Integer code, String msg) {
        return new ResponseVO<>(code, msg, null);
    }

    /**
     * 参数错误（快速调用）
     * 场景：前端传参格式错误、必填项缺失等
     */
    public static <T> ResponseVO<T> paramError(String msg) {
        return new ResponseVO<>(PARAM_ERROR_CODE, msg, null);
    }

    /**
     * 权限不足（快速调用）
     * 场景：用户无权限访问接口
     */
    public static <T> ResponseVO<T> noAuth(String msg) {
        return new ResponseVO<>(NO_AUTH_CODE, msg, null);
    }

    /**
     * 资源不存在（快速调用）
     * 场景：查询的用户/订单/菜单不存在等
     */
    public static <T> ResponseVO<T> notFound(String msg) {
        return new ResponseVO<>(NOT_FOUND_CODE, msg, null);
    }
}