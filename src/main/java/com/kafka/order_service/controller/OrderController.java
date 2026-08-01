package com.kafka.order_service.controller;

import com.kafka.order_service.dto.OrderEvent;
import com.kafka.order_service.service.OrderProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderProducer orderProducer;

    @PostMapping
    public ResponseEntity<OrderEvent> placeOrder(@RequestBody  OrderEvent orderEvent) {
        orderEvent.setOrderId(UUID.randomUUID().toString());
        orderEvent.setStatus("CREATED");

        orderProducer.sendOrderEvent(orderEvent);
        return ResponseEntity.ok(orderEvent);
    }

}
