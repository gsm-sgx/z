package com.hospital.catering.common.exception;

import com.hospital.catering.common.result.ResponseVO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器（统一处理所有Controller层异常）
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 其他异常处理方法不变（省略）

    /**
     * 处理自定义业务异常（BusinessException）
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseVO<Void> handleBusinessException(BusinessException e) {
        log.error("业务异常：{}", e.getMessage());
        return ResponseVO.fail(e.getCode(), e.getMessage());
    }

    // 其他异常处理方法不变（省略）
}