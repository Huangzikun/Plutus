package com.glc.plutus.common;

import lombok.Data;

@Data
public class ApiResponse<T> {
    private String code;
    private String msg;
    private T data;

    public ApiResponse() {
    }

    public ApiResponse(String code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>("0000", "", data);
    }

    public static <T> ApiResponse<T> success(String msg, T data) {
        return new ApiResponse<>("0000", msg, data);
    }

    public static <T> ApiResponse<T> error(String code, String msg) {
        return new ApiResponse<>(code, msg, null);
    }

    public static <T> ApiResponse<T> error(String msg) {
        return new ApiResponse<>("9999", msg, null);
    }
}