package com.example.boot1common;

import lombok.Data;
@Data
public class Result<T> {

    private T data;
    private Integer code;
    private String message;
    // 成功码
    private static final Integer SUCCESS_CODE = 200;
    // 成功消息
    private static final String SUCCESS_MESSAGE = "success";
    // 失败错误码
    private static final Integer FAIL_CODE = 500;
    // 失败消息
    private static final String FAIL_MESSAGE = "fail";

    // 成功返回
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(SUCCESS_CODE);
        result.setMessage(SUCCESS_MESSAGE);
        result.setData(data);
        return result;
    }
    // 失败返回
    public static <T> Result<T> fail(T data) {
        Result<T> result = new Result<>();
        result.setCode(FAIL_CODE);
        result.setMessage(FAIL_MESSAGE);
        result.setData(data);
        return result;
    }

    // ✅ 新增：失败（自定义码 + 自定义消息，无数据）-> 专门给异常处理用
    public static <T> Result<T> fail(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        result.setData(null);
        return result;
    }
}
