package com.example.demo.common;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一返回结果
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {

    // 业务状态码：0 成功，1 失败
    private Integer code;

    // 提示信息
    private String message;

    // 返回数据
    private T data;

    // ===== 成功返回（带数据）=====
    public static <E> Result<E> success(E data) {
        return new Result<>(0, "操作成功", data);
    }

    // ===== 成功返回（不带数据）=====
    public static Result<Void> success() {
        return new Result<>(0, "操作成功", null);
    }

    // ===== 失败返回 =====
    public static <E> Result<E> error(String message) {
        return new Result<>(1, message, null);
    }
}
