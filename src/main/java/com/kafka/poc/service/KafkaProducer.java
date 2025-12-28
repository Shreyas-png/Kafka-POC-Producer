package com.kafka.poc.service;

import com.kafka.poc.model.MessageModel;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
    private final KafkaTemplate<String, MessageModel> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, MessageModel> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String id, String messageContent, String sender){
        MessageModel message = MessageModel.builder()
                .id(id)
                .messageContent(messageContent)
                .sender(sender)
                .build();
        kafkaTemplate.send("message", message.getId(), message)
                .whenComplete((result, ex) -> {
                    if(ex == null){
                        RecordMetadata metadata = result.getRecordMetadata();
                        System.out.println(
                                "Message Sent Successfully | Topic: " + metadata.topic() +
                                        ", Partition: " + metadata.partition() +
                                        ", offset: " + metadata.offset()
                        );
                    }else{
                        System.out.println("Exception Occurred While message Sending: " + ex.getMessage());
                    }
                });
    }
}
