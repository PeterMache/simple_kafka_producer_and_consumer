package com.apache.apacheKafka_Producer.consumer;

import com.apache.apacheKafka_Producer.dto.Customer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class CustomerConsumer {

    @KafkaListener(
            topics = "customer-topic",
            groupId = "customer-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(Customer customer) {
        System.out.println("Received Customer: " + customer);
    }
}
