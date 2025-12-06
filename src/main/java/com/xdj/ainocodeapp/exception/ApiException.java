package com.xdj.ainocodeapp.exception;

/**
 * @author: DJ
 * @date: 2025-11-30  23:24
 * @description:
 */
public class ApiException extends RuntimeException{
    public ApiException() {
    }

    public ApiException(String message) {
        super(message);
    }
}
