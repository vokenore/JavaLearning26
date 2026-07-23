package com.vokennore.main.database;

import com.vokennore.di.annotation.Autowire;
import com.vokennore.di.annotation.Component;
import com.vokennore.main.util.ParametersHolder;

@Component
public class DatabaseImpl implements DatabaseInterface {

    @Autowire
    private ParametersHolder parametersHolder;

    @Override
    public String execute() {
        return parametersHolder.getSomeText();
    }
}
