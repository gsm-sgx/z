package com.hospital.catering.common.result;

import lombok.Data;

/**
 * 全局统一返回结果
 */
@Data
public class ResponseVO<T> {
    // 状态码：200成功，400参数错误，500服务器错误，403权限不足等
    private Integer code;
    // 提示信息
    private String msg;
    // 返回数据
    private T data;

    // 成功响应（无数据）
    public static <T> ResponseVO<T> success() {
        return new ResponseVO<>(200, "操作成功", null);
    }

    // 成功响应（带数据）
    public static <T> ResponseVO<T> success(T data) {
        return new ResponseVO<>(200, "操作成功", data);
    }

    // 失败响应
    public static <T> ResponseVO<T> fail(String msg) {
        return new ResponseVO<>(500, msg, null);
    }

    // 自定义状态码失败响应
    public static <T> ResponseVO<T> fail(Integer code, String msg) {
        return new ResponseVO<>(code, msg, null);
    }
}