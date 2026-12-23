package com.kafka.kafkaconsumer.kafka;

import com.kafka.kafkapractice.config.DTO.User;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaJSONConsumer {

    @KafkaListener(topics = "Second_Topic", groupId = "Second_Group")
    public void receiveJSONMSG(User user){

        System.out.println("JSON MSG received ----------------->"+user);

    }
}