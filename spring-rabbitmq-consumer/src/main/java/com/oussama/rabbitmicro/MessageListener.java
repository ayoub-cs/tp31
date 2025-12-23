package com.oussama.rabbitmicro;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class MessageListener {

    private static final Logger logger = LoggerFactory.getLogger(MessageListener.class);

    @RabbitListener(queues = MQConfig.QUEUE_NAME)
    public void receiveMessage(CustomMessage message) {
        logger.info("Message consommé depuis la queue : {}", message);
        System.out.println(message);
    }
}