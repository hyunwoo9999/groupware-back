package com.company.groupware.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * JPA 공통 설정 (Auditing 등).
 */
@Configuration
@EnableJpaAuditing
public class JpaConfig {
}
