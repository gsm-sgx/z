package com.hospital.catering.pojo.vo.common;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseVO<T> {
    private Integer code; // 响应码：200成功，其他失败
    private String message; // 响应信息
    private T data; // 响应数据（根据接口不同变化）

    // 成功响应（无数据）
    public static <T> ResponseVO<T> success() {
        return new ResponseVO<>(200, "操作成功", null);
    }

    // 成功响应（有数据）
    public static <T> ResponseVO<T> success(T data) {
        return new ResponseVO<>(200, "操作成功", data);
    }

    // 失败响应
    public static <T> ResponseVO<T> fail(String message) {
        return new ResponseVO<>(500, message, null);
    }

    // 自定义响应码失败
    public static <T> ResponseVO<T> fail(Integer code, String message) {
        return new ResponseVO<>(code, message, null);
    }
}