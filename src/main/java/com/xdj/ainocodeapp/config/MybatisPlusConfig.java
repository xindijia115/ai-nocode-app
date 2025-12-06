package com.xdj.ainocodeapp.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.BlockAttackInnerInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author: DJ
 * @date: 2025-11-30  21:59
 * @description: mybatis-plus分页配置
 */
@Configuration
@AllArgsConstructor
public class MybatisPlusConfig {
    /**
     * 注册拦截器
     * 自动分页: PaginationInnerInterceptor
     * sql 性能规范: IllegalSQLInnerInterceptor
     * 防止全表更新与删除: BlockAttackInnerInterceptor
     */
    @Bean
    public MybatisPlusInterceptor mybatisPlusInterceptor() {
        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
        interceptor.addInnerInterceptor(new PaginationInnerInterceptor(DbType.MYSQL)); // 自动分页
//        interceptor.addInnerInterceptor(new IllegalSQLInnerInterceptor()); // sql性能规范
        interceptor.addInnerInterceptor(new BlockAttackInnerInterceptor()); // 全表更新与删除拦截
        return interceptor;
    }
}
