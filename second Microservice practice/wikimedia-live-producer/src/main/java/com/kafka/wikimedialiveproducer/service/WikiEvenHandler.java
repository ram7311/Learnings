package com.kafka.wikimedialiveproducer.service;

import com.launchdarkly.eventsource.MessageEvent;
import com.launchdarkly.eventsource.background.BackgroundEventHandler;
///import org.springframework.kafka.core.KafkaTemplate;

public class WikiEvenHandler implements BackgroundEventHandler {

    private static final String topic = "wiki-recent-change";

/*    private KafkaTemplate<String,String> kafkaTemplate;

    public WikiEvenHandler(KafkaTemplate<String,String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;

    }*/

    @Override
    public void onOpen() throws Exception {

    }

    @Override
    public void onClosed() throws Exception {

    }

    @Override
    public void onMessage(String s, MessageEvent messageEvent) throws Exception {
        System.out.println("Event detected.........................");

       // kafkaTemplate.send(topic, messageEvent.getData());


    }

    @Override
    public void onComment(String s) throws Exception {

    }

    @Override
    public void onError(Throwable throwable) {

    }
}
