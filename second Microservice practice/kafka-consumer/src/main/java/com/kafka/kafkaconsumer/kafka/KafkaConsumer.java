package com.kafka.kafkaconsumer.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {


    @KafkaListener(topics = "First_Topic", groupId = "First_Group")
    public void ReceiveMessage(String msg){

        System.out.println("Message Received -------------> "+msg);


    }

}
