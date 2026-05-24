package com.codingshuttle.utkarsh.module1Introduction;

import com.codingshuttle.utkarsh.module1Introduction.implementation.EmailNotificationService;
import com.codingshuttle.utkarsh.module1Introduction.implementation.SmsNotificationService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

//	@Autowired
//	final NotificationService notificationService; // field dependency injection - avoid
//
//	public Module1IntroductionApplication(NotificationService notificationService) {
//		this.notificationService = notificationService; // constructor based dependency injection - safest & best practice
//	}

//	@Autowired
//	Map<String, NotificationService> notificationServiceMap = new HashMap<>(); // field injection

    final Map<String, NotificationService> notificationServiceMap;

    // constructor based multiple bean injection
    public Module1IntroductionApplication(Map<String, NotificationService> notificationServiceMap) {
        this.notificationServiceMap = notificationServiceMap;
    }

    public static void main(String[] args) {
        SpringApplication.run(Module1IntroductionApplication.class, args);
    }

    @Override
    public void run(String @NonNull ... args) throws Exception {
//		notificationService.send("Hello");
        for (var notificationService : notificationServiceMap.entrySet()) {
            System.out.println(notificationService.getKey());
            notificationService.getValue().send("Hello");
        }
    }
}
