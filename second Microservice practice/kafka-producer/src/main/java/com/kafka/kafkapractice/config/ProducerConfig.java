package com.kafka.kafkapractice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class ProducerConfig {

    @Bean
    public NewTopic firstTopic(){
        return TopicBuilder.name("First_Topic").build();
    }

    @Bean
    public NewTopic secondTopic(){
        return TopicBuilder.name("Second_Topic").build();
    }
}
