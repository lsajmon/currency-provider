package pl.szlify.currency_provider.config;

import org.springframework.amqp.core.Queue;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.RabbitMQContainer;

@Configuration
public class RabbitTestConfiguration {

//    private static final RabbitMQContainer rabbitMQContainer =
//            new RabbitMQContainer("rabbitmq:3.11-management");
//
//    static {
//        rabbitMQContainer.start();
//    }
//
//    @DynamicPropertySource
//    public static void overrideRabbitProperties(DynamicPropertyRegistry registry) {
//        registry.add("spring.rabbitmq.host", rabbitMQContainer::getHost);
//        registry.add("spring.rabbitmq.port", rabbitMQContainer::getAmqpPort);
//        registry.add("spring.rabbitmq.username", rabbitMQContainer::getAdminUsername);
//        registry.add("spring.rabbitmq.password", rabbitMQContainer::getAdminPassword);
//    }

    @Bean
    public Queue ratesQueue() {
        return new Queue("rates_queue", true);
    }
}
