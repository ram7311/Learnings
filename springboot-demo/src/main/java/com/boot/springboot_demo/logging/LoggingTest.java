package com.boot.springboot_demo.logging;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// slf4j --> Simple logging facade for java
@Component
public class LoggingTest {

    Logger log = LoggerFactory.getLogger(LoggingTest.class);

    @PostConstruct
    public void PostConstruct(){

        log.info("I am INFO log...");
        log.debug("I am DEBUG log..");
        log.warn("I am WARN log..");
        log.trace("I am TRACE log.. ");
        log.error("I am ERROR log..");

    }

}
