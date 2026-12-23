package com.boot.profiles_1;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

// spring profiles --> It is used to maintain different properties to different environments
// Bug/Feature raised -> you fixed the bug tested on local(in your laptop/dev) -> Integration -> UAT(User acceptance Testing) --> Production

@Component
public class TestProfiles {

    @Value("${app.database.url}")
    private String dbURL;

    @PostConstruct
    public void printDBURL(){
        System.out.println("DB URL --> "+dbURL);
    }



}
