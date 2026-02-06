package com.company.groupware.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 프론트엔드(React) 연동용 CORS 설정.
 * 다른 PC/IP에서 접속 시(예: http://10.10.11.27:5173) origin 패턴으로 허용.
 */
@Configuration
public class CorsConfig {

    private static final List<String> DEFAULT_PATTERNS = List.of(
            "http://localhost:5173",
            "http://127.0.0.1:5173",
            "http://10.10.11.27:5173",
            "http://*:5173"
    );

    @Value("${cors.allowed-origin-patterns:}")
    private String allowedOriginPatternsConfig;

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        List<String> patterns = StringUtils.hasText(allowedOriginPatternsConfig)
                ? Arrays.stream(allowedOriginPatternsConfig.split(",")).map(String::trim).filter(StringUtils::hasText).collect(Collectors.toList())
                : DEFAULT_PATTERNS;
        config.setAllowedOriginPatterns(patterns);
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
