package com.bank.producer.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
@ComponentScan(basePackages = {"com.bank.producer.repository", "com.bank.producer.service"})
@Import({PropertiesConfig.class, DatabaseConfig.class, JpaConfig.class, KafkaProducerConfig.class})
public class AppConfig {
}
