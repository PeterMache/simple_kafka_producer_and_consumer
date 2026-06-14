package com.apache.apacheKafka_Producer.producer;

import com.apache.apacheKafka_Producer.dto.Customer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CustomerProducer {

    private final KafkaTemplate<String, Customer> kafkaTemplate;
    private static final String TOPIC = "customer-topic";

    public CustomerProducer(KafkaTemplate<String, Customer> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(Customer customer) {
        kafkaTemplate.send(TOPIC, customer);
        System.out.println("Sent Customer: " + customer);
    }
}
