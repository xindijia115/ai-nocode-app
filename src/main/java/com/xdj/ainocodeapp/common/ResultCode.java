package com.xdj.ainocodeapp.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: DJ
 * @date: 2025-11-30  22:05
 * @description: 状态码
 */
@Getter
@AllArgsConstructor
public enum ResultCode {
    SUCCESS(0, "成功"),
    FAIL(40000, "操作失败"),
    PERMISSION_DENIED(40000, "权限不足"),
    PARAM_ERROR(40000, "参数错误"),
    UNAUTHORIZED(40000, "请先登录"),
    SERVER_ERROR(40002, "服务器内部错误");
    Integer code;
    String msg;
}
