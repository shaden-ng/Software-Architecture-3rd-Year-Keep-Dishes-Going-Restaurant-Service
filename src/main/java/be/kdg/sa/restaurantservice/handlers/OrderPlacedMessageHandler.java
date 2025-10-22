package be.kdg.sa.restaurantservice.handlers;

import be.kdg.sa.restaurantservice.config.RabbitMQTopology;
import be.kdg.sa.restaurantservice.domain.order.OrderDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderPlacedMessageHandler {

    private static final Logger log = LoggerFactory.getLogger(OrderPlacedMessageHandler.class);

    @RabbitListener(queues = RabbitMQTopology.EXCHANGE_NAME)
    void onHelloMessageReceived(OrderDto message) {
        log.info("hello: {}", message.toString());
    }
}
