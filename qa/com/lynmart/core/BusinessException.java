package com.lynmart.core;

/** A rule was not met. The message is Vietnamese and safe to show to the user. */
public class BusinessException extends RuntimeException {
    private final String code;

    public BusinessException(String code, String message) {
        super(message);
        this.code = code;
    }

    public String getCode() { return code; }
}
