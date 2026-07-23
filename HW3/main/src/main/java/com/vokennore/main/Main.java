package com.vokennore.main;

import com.vokennore.di.container.IoCContainer;
import com.vokennore.main.controller.MainController;

public class Main {

    public static void main(String[] args) {
        IoCContainer.init("com.vokennore.main");
        MainController controller = IoCContainer.getBean(MainController.class);
        String result = controller.execute();
        System.out.println(result);
    }
}
