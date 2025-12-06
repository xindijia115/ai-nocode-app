package com.xdj.ainocodeapp.annotations;

import com.xdj.ainocodeapp.constant.Role;

import java.lang.annotation.*;

/**
 * @author: DJ
 * @date: 2025-11-30  21:46
 * @description: 权限拦截注解
 */
@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Documented
public @interface Permission {
    Role[] value();
}
