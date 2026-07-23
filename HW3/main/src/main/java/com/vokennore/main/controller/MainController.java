package com.vokennore.main.controller;

import com.vokennore.di.annotation.Autowire;
import com.vokennore.di.annotation.Component;
import com.vokennore.main.service.ServiceInterface;

@Component
public class MainController {

    private final ServiceInterface service;

    @Autowire
    public MainController(ServiceInterface service) {
        this.service = service;
    }

    public String execute() {
        return service.execute();
    }
}
