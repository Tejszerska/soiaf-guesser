package com.practice.soiafguesser;

import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationStartedEvent;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.event.EventListener;

import java.util.List;

@SpringBootApplication
@EnableFeignClients
@Log4j2
public class SoiafGuesserApplication {
    @Autowired
    MainController controller;
    public static void main(String[] args) {
        SpringApplication.run(SoiafGuesserApplication.class, args);
    }

    @EventListener(ApplicationStartedEvent.class)
    public void makeRequest(){
         CharacterResponse chR1 = controller.getCharacter(100);
         System.out.println(chR1);

    }
}
