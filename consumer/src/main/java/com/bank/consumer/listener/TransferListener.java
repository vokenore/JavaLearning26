package com.bank.consumer.listener;

import com.bank.consumer.dto.TransferMessage;
import com.bank.consumer.service.TransferProcessingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TransferListener {

    private static final Logger log = LoggerFactory.getLogger(TransferListener.class);

    private final TransferProcessingService transferProcessingService;

    public TransferListener(TransferProcessingService transferProcessingService) {
        this.transferProcessingService = transferProcessingService;
    }

    @KafkaListener(topics = "${kafka.topic}", groupId = "${kafka.group-id}", containerFactory = "batchFactory")
    public void onMessages(List<TransferMessage> messages, Acknowledgment acknowledgment) {
        log.info("Received a batch of {} messages", messages.size());

        for (TransferMessage message : messages) {
            try {
                transferProcessingService.processTransfer(message);
            } catch (Exception e) {
                log.error("Unexpected error while processing transfer {}", message.getId(), e);
            }
        }

        acknowledgment.acknowledge();
    }
}
