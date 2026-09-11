package com.bank.producer.service;

import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.stereotype.Component;

@Component
public class AccountInitializer implements SmartInitializingSingleton {

    private final AccountInitializerService accountInitializerService;

    public AccountInitializer(AccountInitializerService accountInitializerService) {
        this.accountInitializerService = accountInitializerService;
    }

    @Override
    public void afterSingletonsInstantiated() {
        accountInitializerService.initializeAccounts();
    }
}
