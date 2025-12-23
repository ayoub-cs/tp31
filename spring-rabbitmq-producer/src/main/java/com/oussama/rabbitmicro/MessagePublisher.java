package com.oussama.rabbitmicro;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.UUID;

@RestController
public class MessagePublisher {

    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public MessagePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/publish")
    public String sendMessage(@RequestBody CustomMessage incomingMessage) {
        incomingMessage.setMessageId(UUID.randomUUID().toString());
        incomingMessage.setMessageDate(new Date());

        rabbitTemplate.convertAndSend(
                MQConfig.EXCHANGE_NAME,
                MQConfig.ROUTING_KEY,
                incomingMessage
        );

        return "Message Published";
    }
}