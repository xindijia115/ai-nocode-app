package com.xdj.ainocodeapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: DJ
 * @date: 2025-11-13  22:48
 * @description: 心跳接口
 */
@RestController
public class HelloController {

    @GetMapping("/health")
    public String ok() {
        return "ok";
    }
}
