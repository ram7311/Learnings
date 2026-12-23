package com.kafka.kafkapractice.config.controller;

import com.kafka.kafkapractice.config.DTO.User;
import com.kafka.kafkapractice.config.kafka.KafkaJSONProducer;
import com.kafka.kafkapractice.config.kafka.KafkaProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/kafka")
@RestController
public class HelloController {

    @Autowired
    private KafkaProducer kafkaProducer;

    @Autowired
    private KafkaJSONProducer kafkaJSONProducer;


    @GetMapping("/hello")
    public ResponseEntity<String> message(@RequestParam("hello") String msg){
        //kafkaProducer.sendMessage(msg);
        return ResponseEntity.ok("Message sent");

    }

    @GetMapping("/user")
    public ResponseEntity<String> message(@RequestBody User user){
        kafkaJSONProducer.sendJSONMsg(user);
        return ResponseEntity.ok("JSON Message sent");

    }

}
