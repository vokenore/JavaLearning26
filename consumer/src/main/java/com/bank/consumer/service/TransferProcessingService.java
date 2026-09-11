package com.bank.consumer.service;

import com.bank.consumer.dto.TransferMessage;
import com.bank.consumer.entity.Account;
import com.bank.consumer.repository.AccountRepository;
import com.bank.consumer.repository.TransferRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TransferProcessingService {

    private static final Logger log = LoggerFactory.getLogger(TransferProcessingService.class);

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;
    private final TransferTransactionExecutor transactionExecutor;

    public TransferProcessingService(AccountRepository accountRepository,
                                      TransferRepository transferRepository,
                                      TransferTransactionExecutor transactionExecutor) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
        this.transactionExecutor = transactionExecutor;
    }

    public void processTransfer(TransferMessage message) {
        log.info("Start processing transfer {}", message.getId());

        if (transferRepository.existsById(message.getId())) {
            log.info("Transfer {} was already processed, skipping", message.getId());
            return;
        }

        Optional<Account> debitOpt = accountRepository.findById(message.getDebitAccountId());
        Optional<Account> creditOpt = accountRepository.findById(message.getCreditAccountId());

        if (debitOpt.isEmpty() || creditOpt.isEmpty()) {
            log.error("Validation failed for transfer {}: account not found (debit={}, credit={})",
                    message.getId(), message.getDebitAccountId(), message.getCreditAccountId());
            return;
        }

        Account debit = debitOpt.get();
        Account credit = creditOpt.get();

        if (debit.getBalance().compareTo(message.getAmount()) < 0) {
            log.error("Validation failed for transfer {}: insufficient funds on account {} (balance={}, requested={})",
                    message.getId(), debit.getId(), debit.getBalance(), message.getAmount());
            return;
        }

        try {
            transactionExecutor.executeTransfer(message, debit, credit);
            log.info("Transfer {} processed successfully", message.getId());
        } catch (Exception e) {
            log.error("Transaction failed while processing transfer {}", message.getId(), e);
            transactionExecutor.recordFailedTransfer(message);
        }
    }
}
