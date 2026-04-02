package com.example.producer.Producer_service;

import com.example.producer.Dto.OrderRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class ProducerController {

    private final KafkaProducerService kafkaProducerService;

    @Autowired
    public ProducerController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping
    public ResponseEntity<String>createdOrder(@RequestBody OrderRequestDto order){
        kafkaProducerService.sendOrder(order);
        return ResponseEntity.ok("order send to the kafka" + order.getId());
    }
}

