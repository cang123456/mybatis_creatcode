package com.example.wmstest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

/**
 * 适配高版本Spring Boot的跨域配置（解决 allowCredentials + * 冲突问题）
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // 关键修改：用 allowedOriginPatterns 替代 allowedOrigins，支持通配符+允许携带Cookie
        // 开发环境用 * 匹配所有域名，生产环境可改为具体域名（如 http://*.yourdomain.com）
        config.addAllowedOriginPattern("*");

        // 允许携带Cookie（如果不需要可以设为false，此时也可以用 allowedOrigins = "*"）
        config.setAllowCredentials(true);

        // 允许所有HTTP请求方法
        config.addAllowedMethod("*");

        // 允许所有请求头
        config.addAllowedHeader("*");

        // 预检请求缓存时间（减少OPTIONS请求次数）
        config.setMaxAge(3600L);

        // 配置生效路径（所有接口）
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}