package com.kafka.poc.controller;

import com.kafka.poc.dto.MessageRequest;
import com.kafka.poc.service.KafkaProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/message")
public class MessageController {

    private final KafkaProducer kafkaProducer;
    public MessageController(KafkaProducer kafkaProducer){
        this.kafkaProducer = kafkaProducer;
    }

    @GetMapping("health")
    public ResponseEntity<String> checkHealth(){
        return ResponseEntity.ok("Kafka producer running");
    }

    @PostMapping("/sendmessage")
    public ResponseEntity<String> sendMessage(@RequestBody MessageRequest messageRequest){
        String id = UUID.randomUUID().toString();
        kafkaProducer.sendMessage(id, messageRequest.getMessageContent(), messageRequest.getSender());
        return ResponseEntity.ok("message sent with id: " + id);
    }

}
