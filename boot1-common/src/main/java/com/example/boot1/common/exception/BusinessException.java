package com.example.boot1.common.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private Integer code;

    // 只传消息（调用父类存 message）
    public BusinessException(String message) {
        super(message);
        this.code = 500; // 默认失败码，和 Result 的 FAIL_CODE 对应
    }

    // 传消息 + 自定义码
    public BusinessException(Integer code,String message) {
        super(message);
        this.code = code;
    }
}
