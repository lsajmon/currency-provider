//package pl.szlify.currency_provider.container;
//
//import org.springframework.test.context.DynamicPropertyRegistry;
//import org.springframework.test.context.DynamicPropertySource;
//import org.testcontainers.containers.RabbitMQContainer;
//import org.testcontainers.junit.jupiter.Container;
//import org.testcontainers.junit.jupiter.Testcontainers;
//
//@Testcontainers
//public interface RabbitTestContainter {
//
//    String DOCKER_IMAGE_NAME = "rabbitmq:3";
//
//    @Container
//    RabbitMQContainer container = new RabbitMQContainer(DOCKER_IMAGE_NAME);
//
//    @DynamicPropertySource
//    private static void registerProperties(DynamicPropertyRegistry registry) {
//        registry.add("spring.rabbitmq.host", container::getHost);
//        registry.add("spring.rabbitmq.port", container::getAmqpPort);
//        registry.add("spring.rabbitmq.username", container::getAdminUsername);
//        registry.add("spring.rabbitmq.password", container::getAdminPassword);
//    }
//}
