package com.dharmendra.main.service;

import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "my_topics",groupId = "group_id")
    public void consume(String message) {
        System.out.println("Consuming message: " + message);
    }
}
