package com.xdj.ainocodeapp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
//@MapperScan("com.xdj.ainocodeapp.mapper")
public class AiNocodeAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(AiNocodeAppApplication.class, args);
    }

}
