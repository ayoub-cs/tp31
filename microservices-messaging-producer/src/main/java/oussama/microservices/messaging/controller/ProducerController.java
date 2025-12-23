package oussama.microservices.messaging.controller;

import oussama.microservices.messaging.domain.User;
import oussama.microservices.messaging.service.ProducerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProducerController {

    private static final Logger log = LoggerFactory.getLogger(ProducerController.class);
    private final ProducerService producerService;

    public ProducerController(ProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping("/produce")
    public ResponseEntity<String> produceUser(@RequestBody User user) {
        producerService.publishUser(user);
        log.info("Utilisateur publié vers RabbitMQ : {}", user);
        return ResponseEntity.ok("Utilisateur envoyé : " + user);
    }
}