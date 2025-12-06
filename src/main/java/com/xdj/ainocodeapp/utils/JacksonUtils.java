package com.xdj.ainocodeapp.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xdj.ainocodeapp.exception.ServiceException;
import lombok.extern.slf4j.Slf4j;

/**
 * @author: DJ
 * @date: 2025-11-30  22:22
 * @description:
 */
@Slf4j
public class JacksonUtils {
    public static <T> String toJsonStr(T bean) {
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(bean);
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServiceException("json转换错误");
        }
    }
}
