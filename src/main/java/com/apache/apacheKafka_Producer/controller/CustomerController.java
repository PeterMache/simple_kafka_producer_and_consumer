package com.apache.apacheKafka_Producer.controller;

import com.apache.apacheKafka_Producer.dto.Customer;
import com.apache.apacheKafka_Producer.producer.CustomerProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerProducer producer;

    public CustomerController(CustomerProducer producer) {
        this.producer = producer;
    }

    @PostMapping
    public String sendCustomer(@RequestBody Customer customer) {
        producer.send(customer);
        return "Customer sent to Kafka!";
    }
}
