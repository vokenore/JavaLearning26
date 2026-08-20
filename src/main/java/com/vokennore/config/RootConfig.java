package com.vokennore.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

@Configuration
@ComponentScan(basePackages = {"com.vokennore.repository", "com.vokennore.service"})
@Import({PropertiesConfig.class, DatabaseConfig.class, LiquibaseConfig.class, JpaConfig.class})
public class RootConfig {
}
