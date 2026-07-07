package com.lao.core.enums;

public enum StatusCode{
    SUCCESS(0, "Thành công"),
    FAILURE(1, "Thất bại"),
    NOT_FOUND(2, "Không tìm thấy tài nguyên"),
    UNAUTHORIZED(3, "Unauthorized");

    private final int value;
    private final String message;

    StatusCode(int value, String message) {
        this.value = value;
        this.message = message;
    }

    public int getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }
}
