package com.hospital.catering.common.exception;

import lombok.Data;

/**
 * 业务异常类（用于登出等场景的自定义异常）
 */
@Data
public class BusinessException extends RuntimeException {

    private Integer code; // 异常状态码
    private String msg;  // 异常信息

    public BusinessException(String msg) {
        super(msg);
        this.code = 400;
        this.msg = msg;
    }

    public BusinessException(Integer code, String msg) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }
}