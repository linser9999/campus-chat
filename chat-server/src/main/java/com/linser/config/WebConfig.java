package com.linser.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    /***
     * 允许所有来源访问（开发环境使用）
     * @param registry
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")           // 所有接口
                .allowedOrigins("*")         // 允许所有来源（开发环境）
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")  // 允许方法
                .allowedHeaders("*")         // 允许所有请求头
                .allowCredentials(false)     // 是否允许发送cookie
                .maxAge(3600);               // 预检请求缓存时间（秒）
    }
}