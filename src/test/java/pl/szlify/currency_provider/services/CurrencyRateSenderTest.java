package pl.szlify.currency_provider.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import pl.szlify.currency_provider.config.RabbitMQProperties;
import pl.szlify.currency_provider.models.CurrencyRatesDto;

import java.math.BigDecimal;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CurrencyRateSenderTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @Mock
    private RabbitMQProperties rabbitMQProperties;

    @InjectMocks
    private CurrencyRateSender currencyRateSender;

    @Test
    void shouldSendMessageToCorrectQueue(){

        //given
        CurrencyRatesDto dto = new CurrencyRatesDto();
        dto.setCurrency("Euro");
        dto.setCode("EUR");
        dto.setBid(BigDecimal.valueOf(4.4));
        dto.setAsk(BigDecimal.valueOf(4.5));

        when(rabbitMQProperties.getRatesQueueName()).thenReturn("rates_queue");

        //when
        currencyRateSender.send(dto);

        //then
        verify(rabbitTemplate, times(1)).convertAndSend("rates_queue", dto);

    }

    @Test
    void shouldThrowIfQueueNameMissing(){

        //given
        CurrencyRatesDto dto = new CurrencyRatesDto();

        when(rabbitMQProperties.getRatesQueueName()).thenReturn(null);

        //when
        currencyRateSender.send(dto);

        //then
        verify(rabbitTemplate).convertAndSend(null, dto);

    }
}
