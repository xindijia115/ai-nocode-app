package com.xdj.ainocodeapp.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: DJ
 * @date: 2025-11-30  21:49
 * @description: 等级权限角色
 */
@Getter
@AllArgsConstructor
public enum Role {
    SUPER_ADMIN("super_admin", "super_admin","super_admin_%s"),
    ADMIN("admin", "admin","admin_%s"),
    USER("user", "user","user_%s"),
    DEPART("depart", "depart","depart_%s"),
    UNKNOWN("unknown", "unknown","");
    private final String code;
    private final String name;
    private final String prefix;

    /**
     * 通过code获取对应枚举
     */
    public static Role codeOf(String code) {
        // 反射获取当前枚举类别
        Role[] enumConstants = Role.class.getEnumConstants();
        for (Role role : enumConstants) {
            // 比较code
            if (role.getCode().equals(code)) {
                return role;
            }
        }
        return UNKNOWN;
    }
}
