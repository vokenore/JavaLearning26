package com.bank.producer.service;

import com.bank.producer.dto.TransferMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Component
public class TransferGeneratorScheduler {

    private static final Logger log = LoggerFactory.getLogger(TransferGeneratorScheduler.class);
    private static final Random RANDOM = new Random();

    private final AccountInitializerService accountInitializerService;
    private final KafkaTemplate<String, TransferMessage> kafkaTemplate;
    private final String topic;

    public TransferGeneratorScheduler(AccountInitializerService accountInitializerService,
                                       KafkaTemplate<String, TransferMessage> kafkaTemplate,
                                       @Value("${kafka.topic}") String topic) {
        this.accountInitializerService = accountInitializerService;
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    @Scheduled(fixedDelay = 200)
    public void generateTransfer() {
        List<Long> accountIds = accountInitializerService.getAccountIds();
        if (accountIds.size() < 2) {
            log.warn("Not enough accounts to generate a transfer");
            return;
        }

        Long debitId = accountIds.get(RANDOM.nextInt(accountIds.size()));
        Long creditId;
        do {
            creditId = accountIds.get(RANDOM.nextInt(accountIds.size()));
        } while (creditId.equals(debitId));

        BigDecimal amount = BigDecimal.valueOf(1 + RANDOM.nextInt(500));
        UUID transferId = UUID.randomUUID();

        TransferMessage message = new TransferMessage(transferId, debitId, creditId, amount);

        kafkaTemplate.send(topic, message);
        log.info("Sent transfer message {}: {} -> {}, amount {}", transferId, debitId, creditId, amount);
    }
}
