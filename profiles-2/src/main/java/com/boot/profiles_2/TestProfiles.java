package com.boot.profiles_2;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TestProfiles {

    @Value("${app.database.url}")
    private String dbURL;

    @PostConstruct
    public void printDBURL(){
        System.out.println("DB URL ---> "+dbURL);
    }
}
