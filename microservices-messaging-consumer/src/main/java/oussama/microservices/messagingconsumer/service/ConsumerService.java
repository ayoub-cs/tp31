package oussama.microservices.messagingconsumer.service;

import oussama.microservices.messagingconsumer.domain.User;
import oussama.microservices.messagingconsumer.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

    private static final Logger log = LoggerFactory.getLogger(ConsumerService.class);
    private final UserRepository repository;

    @Value("${spring.rabbitmq.queue}")
    private String queueName;

    public ConsumerService(UserRepository repository) {
        this.repository = repository;
    }

    @RabbitListener(queues = "${spring.rabbitmq.queue}")
    public void processIncomingUser(User user) {
        User persisted = repository.save(user);
        log.info("Message reçu de la queue '{}' → {}", queueName, user);
        log.info("Utilisateur persisté en base de données : {}", persisted);
    }
}