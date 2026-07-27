package com.vokennore.controller;


import com.vokennore.service.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MainController {

    private final ServiceInterface service;

    @Autowired
    public MainController(ServiceInterface service) {
        this.service = service;
    }

    public String execute() {
        return service.execute();
    }
}
