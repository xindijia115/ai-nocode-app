package com.xdj.ainocodeapp.controller.common;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.java.Log;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.HashMap;
import java.util.Map;

/**
 * @author: DJ
 * @date: 2025-11-30  22:07
 * @description: 控制器增强
 */
@Log
public class BaseController {


    /**
     * 获取目前用户的id和role
     * @return id和role数组
     */
    protected Map<String, Object> getCurrentUser() {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        assert attributes != null;
        HttpServletRequest request = attributes.getRequest();
        Map<String, Object> result = new HashMap<>();
        result.put("uid", request.getAttribute("uid"));
        result.put("role", request.getAttribute("role"));
        return result;
    }

    /**
     * 获取用户uid
     * @return uid
     */
    public int getUid() {
        return (int) getCurrentUser().get("uid");
    }

    /**
     * 获取用户role
     * @return role
     * */
    public int getRole(){
        return (int)getCurrentUser().get("role");
    }

}