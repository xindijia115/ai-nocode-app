package com.xdj.ainocodeapp.exception;

/**
 * @author: DJ
 * @date: 2025-11-30  21:55
 * @description: 权限异常
 */
public class PermissionException extends RuntimeException{

    public PermissionException() {
        super();
    }

    public PermissionException(String message) {
        super(message);
    }

}
