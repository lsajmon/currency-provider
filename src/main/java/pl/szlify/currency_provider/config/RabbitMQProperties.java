package pl.szlify.currency_provider.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "rabbit")
@Getter
@Setter
public class RabbitMQProperties {

    private String ratesQueueName;

}
