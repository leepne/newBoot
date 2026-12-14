package com.example.boot1.exception;

import com.example.boot1.common.exception.BusinessException;
import com.example.boot1common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    // 处理业务异常
    @ExceptionHandler(BusinessException.class)
    public Result<Void> handleBusinessException(BusinessException e) {
        log.warn("业务异常[{}]: {}", e.getCode(), e.getMessage());
        return Result.fail(e.getCode(), e.getMessage());
    }

    // 兜底系统异常（可选）
    @ExceptionHandler(Exception.class)
    public Result<Void> handleSysEx(Exception e) {
        log.error("系统异常:", e);
        return Result.fail(500, "系统繁忙，请稍后重试");
    }
}
