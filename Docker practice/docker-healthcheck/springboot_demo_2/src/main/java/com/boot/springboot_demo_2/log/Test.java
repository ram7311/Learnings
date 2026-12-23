package com.boot.springboot_demo_2.log;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// slf4j --> simple log facade for java

@Component
public class Test {

    Logger log = LoggerFactory.getLogger(Test.class);

    @PostConstruct
    public void logLevels(){

        log.info("I am INFO log LEVEL");
        log.warn("I am WARN log LEVEL");
        log.error("I am ERROR log LEVEL");
        log.debug("I am DEBUG log LEVEL");
        log.trace("I am TRACE log LEVEL");

    }

/*    public static void main(String[] args) {

        System.out.println("Hello i am log");
    }
    */
}
