package pl.szlify.currency_provider.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import pl.szlify.currency_provider.config.RabbitMQProperties;
import pl.szlify.currency_provider.models.CurrencyRatesDto;

@Service
@Slf4j
@RequiredArgsConstructor
public class CurrencyRateSender {

    private final RabbitTemplate rabbitTemplate;
    private final RabbitMQProperties rabbitMQProperties;

    public void send(CurrencyRatesDto currencyRatesDto) {
        rabbitTemplate.convertAndSend(rabbitMQProperties.getRatesQueueName(), currencyRatesDto);
        log.info("Sent: {}", currencyRatesDto);
    }
}
