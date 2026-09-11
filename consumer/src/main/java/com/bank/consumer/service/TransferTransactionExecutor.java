package com.bank.consumer.service;

import com.bank.consumer.dto.TransferMessage;
import com.bank.consumer.entity.Account;
import com.bank.consumer.entity.Transfer;
import com.bank.consumer.entity.TransferStatus;
import com.bank.consumer.repository.AccountRepository;
import com.bank.consumer.repository.TransferRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Component
public class TransferTransactionExecutor {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;

    public TransferTransactionExecutor(AccountRepository accountRepository, TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }

    @Transactional
    public void executeTransfer(TransferMessage message, Account debit, Account credit) {
        debit.setBalance(debit.getBalance().subtract(message.getAmount()));
        credit.setBalance(credit.getBalance().add(message.getAmount()));
        accountRepository.update(debit);
        accountRepository.update(credit);

        Transfer transfer = new Transfer(message.getId(), debit.getId(), credit.getId(), message.getAmount(), TransferStatus.DONE);
        transferRepository.save(transfer);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void recordFailedTransfer(TransferMessage message) {
        Transfer transfer = new Transfer(message.getId(), message.getDebitAccountId(), message.getCreditAccountId(),
                message.getAmount(), TransferStatus.FAILED);
        transferRepository.save(transfer);
    }
}
