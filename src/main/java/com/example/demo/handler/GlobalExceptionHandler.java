package com.example.demo.handler;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.util.StringUtils;
import com.example.demo.common.Result;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理@Valid校验失败的异常 - RequestBody参数验证
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult()
                .getFieldError()
                .getDefaultMessage();
        System.out.println("【@Valid校验异常】" + message);
        return Result.error(message);
    }

    /**
     * 处理@Validated校验失败的异常 - 路径参数/查询参数验证
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public Result handleConstraintViolationException(ConstraintViolationException e) {
        String message = e.getMessage();
        System.out.println("【@Validated校验异常】" + message);
        return Result.error(message);
    }

    /**
     * 处理其他所有异常
     */
    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        e.printStackTrace();
        return Result.error(StringUtils.hasLength(e.getMessage()) ? e.getMessage() : "服务器异常，请联系管理员");
    }
    
}
