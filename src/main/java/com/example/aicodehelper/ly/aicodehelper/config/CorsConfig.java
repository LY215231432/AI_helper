package com.example.aicodehelper.ly.aicodehelper.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

//    @Bean
//    public CorsFilter corsFilter() {
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        CorsConfiguration config = new CorsConfiguration();
//        // 允许所有源（生产环境建议指定具体允许的源）
//        config.addAllowedOriginPattern("*");
//        // 允许发送 Cookie（根据实际需求决定是否开启）
//        config.setAllowCredentials(true);
//        // 允许的请求方法
//        config.addAllowedMethod("*");
//        // 允许的请求头，这里设置了常见的，可按需调整
//        config.addAllowedHeader("*");
//        // 暴露的响应头，若前端需要获取自定义响应头可在此添加
//        config.addExposedHeader("*");
//
//        source.registerCorsConfiguration("/**", config);
//        return new CorsFilter(source);
//    }

//     也可通过重写 addCorsMappings 方式配置跨域，和上面 Bean 方式选一种即可，效果类似
     @Override
     public void addCorsMappings(CorsRegistry registry) {
         registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowCredentials(true)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .exposedHeaders("*");
     }
}