# TP RabbitMQ - Microservices Spring Boot

## Structure du projet

- **spring-rabbitmq-producer** : Producer REST (port 8123) → envoie messages JSON vers RabbitMQ (exchange topic)
- **spring-rabbitmq-consumer** : Consumer (port 8223) → écoute et affiche les messages en console
- **microservices-messaging-producer** : Producer REST (port 8081) → envoie objets User vers RabbitMQ (exchange direct)
- **microservices-messaging-consumer** : Consumer → reçoit les User et les persiste en base MySQL (table user)

## Pré-requis
- RabbitMQ (ports 5672 et 15672)
- MySQL avec base `testdb`

## Lancement
1. Démarrer RabbitMQ et MySQL
2. Lancer les consumers en premier
3. Lancer les producers
4. Tester avec Postman (endpoints /publish et /api/produce)

Tout fonctionne avec sérialisation JSON et persistance JPA.