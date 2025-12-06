package com.xdj.ainocodeapp.exception;

/**
 * @author: DJ
 * @date: 2025-11-30  21:53
 * @description: 业务异常
 */
public class ServiceException extends RuntimeException{
    public ServiceException() {
    }

    public ServiceException(String message) {
        super(message);
    }
}
