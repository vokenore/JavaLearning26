package com.bank.consumer.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.kafka.annotation.EnableKafka;

@Configuration
@EnableKafka
@ComponentScan(basePackages = {"com.bank.consumer.repository", "com.bank.consumer.service", "com.bank.consumer.listener"})
@Import({PropertiesConfig.class, DatabaseConfig.class, JpaConfig.class, KafkaConsumerConfig.class})
public class AppConfig {
}
