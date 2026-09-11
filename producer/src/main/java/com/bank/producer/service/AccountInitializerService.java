package com.bank.producer.service;

import com.bank.producer.entity.Account;
import com.bank.producer.repository.AccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AccountInitializerService {

    private static final Logger log = LoggerFactory.getLogger(AccountInitializerService.class);
    private static final int INITIAL_ACCOUNTS_COUNT = 1000;
    private static final Random RANDOM = new Random();

    private final AccountRepository accountRepository;
    private final Map<Long, BigDecimal> accountBalances = new ConcurrentHashMap<>();

    public AccountInitializerService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Transactional
    public void initializeAccounts() {
        long existingCount = accountRepository.count();

        if (existingCount == 0) {
            log.info("Accounts table is empty, generating {} accounts", INITIAL_ACCOUNTS_COUNT);
            for (int i = 0; i < INITIAL_ACCOUNTS_COUNT; i++) {
                BigDecimal balance = BigDecimal.valueOf(1000 + RANDOM.nextInt(9000));
                Account saved = accountRepository.save(new Account(balance));
                accountBalances.put(saved.getId(), balance);
            }
        } else {
            log.info("Accounts table already has {} rows, loading existing accounts", existingCount);
            for (Account account : accountRepository.findAll()) {
                accountBalances.put(account.getId(), account.getBalance());
            }
        }

        log.info("Loaded {} accounts into local map", accountBalances.size());
    }

    public List<Long> getAccountIds() {
        return List.copyOf(accountBalances.keySet());
    }
}
