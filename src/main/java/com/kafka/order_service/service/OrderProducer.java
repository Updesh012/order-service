package com.kafka.order_service.service;

import com.kafka.order_service.StringLiterals;
import com.kafka.order_service.dto.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public void sendOrderEvent(OrderEvent event) {
        CompletableFuture<SendResult<String, OrderEvent>> future = kafkaTemplate.send(StringLiterals.ORDER_EVENT, event.getOrderId(), event);

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("Send order event: {} to partition: {}", event.getOrderId(), result.getRecordMetadata().partition());
            } else {
                log.error("Failed to send order event : {}", event.getOrderId(), ex);
            }
        });
    }
}
