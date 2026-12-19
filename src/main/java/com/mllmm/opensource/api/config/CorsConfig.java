package com.mllmm.opensource.api.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * AJAX请求跨域
 *
 * @author mango
 * {@code @date} 2023/12/13
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    /**
     * 允许跨域请求的方法
     */
    static final String[] ORIGINS = new String[]{"GET", "POST", "PUT", "DELETE"};

    /**
     * 跨域请求配置
     *
     * @param registry 跨域请求配置
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**").allowedOriginPatterns("*").allowCredentials(true).allowedMethods(ORIGINS)
                .maxAge(3600);
    }
}
