package be.kdg.sa.restaurantservice.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQTopology {
//    public static final String HELLO_QUEUE_NAME = "hello-queue";
//    public static final String SOMETHING_QUEUE_NAME = "something-queue";
//
//
//    @Bean
//    Queue helloQueue() {
//        return QueueBuilder.nonDurable(HELLO_QUEUE_NAME).build();
//    }
//
//    @Bean
//    Queue somethingQueue() {
//        return QueueBuilder.nonDurable(SOMETHING_QUEUE_NAME).build();
//    }
//
//    @Bean
//    Binding helloQueueToDemoExchangeBinding() {
//        return BindingBuilder.bind(helloQueue()).to(demoExchange()).with("say.hello.*");
//    }
//
//    @Bean
//    Binding somethingQueueToDemoExchangeBinding() {
//        return BindingBuilder.bind(somethingQueue()).to(demoExchange()).with("say.something.*");
//    }

    public static final String ORDER_PLACED_NAME = "exchange";

    @Bean
    TopicExchange Exchange() {
        return new TopicExchange(ORDER_PLACED_NAME);
    }

    @Bean
    Queue orderPlacedQueue() {
        return QueueBuilder.nonDurable(ORDER_PLACED_NAME).build();
    }


    @Bean
    Binding orderPlacedQueueToExchangeBinding() {
        return BindingBuilder.bind(orderPlacedQueue()).to(Exchange()).with("order.placed.*");
    }

}

