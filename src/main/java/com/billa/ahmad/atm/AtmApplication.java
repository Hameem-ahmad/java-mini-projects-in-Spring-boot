package com.billa.ahmad.atm;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AtmApplication {

    public static void main(String[] args) {
        SpringApplication.run(AtmApplication.class, args);
    }


    public void run(String... args) {
        AtmService atmService = new AtmService();
        AtmController atmController = new AtmController(atmService);

        atmController.startAtm();
    }
}
