package com.kafka.wikimedialiveproducer.service;

import com.launchdarkly.eventsource.EventSource;
import com.launchdarkly.eventsource.StreamException;
import com.launchdarkly.eventsource.background.BackgroundEventHandler;
//import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.net.URI;

@Service
public class WikiProducer {

/*    private KafkaTemplate<String, String> kafkaTemplate;

    public WikiProducer(KafkaTemplate<String, String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }*/

    public void sendMSG(String msg) throws StreamException {


        //BackgroundEventHandler handler = new WikiEvenHandler();


        // kafkaTemplate.send("wiki-recent-change",msg);

    }
}
