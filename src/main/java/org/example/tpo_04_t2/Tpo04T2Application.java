package org.example.tpo_04_t2;

import org.example.tpo_04_t2.controllers.MainController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Tpo04T2Application {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(Tpo04T2Application.class, args);

        MainController mainController = context.getBean(MainController.class);

        mainController.run();
    }

}
