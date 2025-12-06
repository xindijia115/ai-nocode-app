package com.xdj.ainocodeapp.exception;

/**
 * @author: DJ
 * @date: 2025-11-30  21:54
 * @description: 参数异常
 */
public class ParamErrorException extends RuntimeException{
    public ParamErrorException() {
    }

    public ParamErrorException(String message) {
        super(message);
    }
}
