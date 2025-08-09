package pl.szlify.currency_provider;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;
import pl.szlify.currency_provider.config.RabbitMQProperties;

@SpringBootApplication
@EnableFeignClients
@EnableScheduling
@EnableConfigurationProperties(RabbitMQProperties.class)
public class CurrencyProviderApplication {
	public static void main(String[] args) {
		SpringApplication.run(CurrencyProviderApplication.class, args);
	}
}
