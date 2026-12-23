package com.kafka.kafkapractice.config.kafka;

import com.kafka.kafkapractice.config.DTO.User;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class KafkaJSONProducer {

    private KafkaTemplate<String, User> kafkaTemplate;

    public KafkaJSONProducer(KafkaTemplate kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendJSONMsg(User user){

        Message<User> msg = MessageBuilder.withPayload(user).setHeader(KafkaHeaders.TOPIC,"Second_Topic").build();
        kafkaTemplate.send(msg);

    }

}
