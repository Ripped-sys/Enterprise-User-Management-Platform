package com.ripped.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration //标注他一个配置类
public class CorsConfig {

    /*跨域基础配置*/
    private CorsConfiguration buildConfig(){
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.addAllowedHeader("*"); //所有的Http请求头全部通过
        corsConfiguration.addAllowedOrigin("*");//所有的请求数据源全部通过
        corsConfiguration.addAllowedMethod("*");//所有的请求方法全部通过
        return corsConfiguration;
    }

    @Bean/*所有的请求地址全部放行*/
    public CorsFilter corsFilter(){
        UrlBasedCorsConfigurationSource urlBasedCorsConfigurationSource = new UrlBasedCorsConfigurationSource();
        urlBasedCorsConfigurationSource.registerCorsConfiguration("/**",buildConfig());
        return new CorsFilter(urlBasedCorsConfigurationSource);
    }
}
