package com.vokennore.main.service;

import com.vokennore.di.annotation.Autowire;
import com.vokennore.di.annotation.Component;
import com.vokennore.main.database.DatabaseInterface;

@Component
public class ServiceImpl implements ServiceInterface {

    private DatabaseInterface database;

    @Autowire
    public void setDatabase(DatabaseInterface database) {
        this.database = database;
    }

    @Override
    public String execute() {
        return database.execute();
    }
}
