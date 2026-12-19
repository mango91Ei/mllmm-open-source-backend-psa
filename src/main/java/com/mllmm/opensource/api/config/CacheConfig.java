package com.mllmm.opensource.api.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * @author mango
 * {@code @date} 2026/3/19 15:49
 */
@Configuration
public class CacheConfig {

    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager("fortune");
        cacheManager.setCaffeine(Caffeine.newBuilder()
                // 写入1小时后过期
                .expireAfterWrite(1, TimeUnit.HOURS)
                // 最大缓存条目数
                .maximumSize(1000)
                // 开启统计（可选）
                .recordStats());
        return cacheManager;
    }
}
