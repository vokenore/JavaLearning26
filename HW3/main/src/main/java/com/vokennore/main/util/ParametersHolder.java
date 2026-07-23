package com.vokennore.main.util;

import com.vokennore.di.annotation.Component;
import com.vokennore.di.annotation.Value;

@Component
public class ParametersHolder {

    @Value("my.param.db")
    private String someText;

    public String getSomeText() {
        return someText;
    }
}
