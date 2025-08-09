package pl.szlify.currency_provider.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import pl.szlify.currency_provider.config.RabbitTestConfiguration;
//import pl.szlify.currency_provider.container.RabbitTestContainter;
import pl.szlify.currency_provider.models.CurrencyRatesDto;

import java.math.BigDecimal;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Import(RabbitTestConfiguration.class)
public class CurrencyProviderTest {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @BeforeEach
    void clearQueue() {

        while (rabbitTemplate.receive("rates_queue") != null) {

        }
    }


    @Test
    void shouldSendCurrencyRatesDto(){

        //given
        CurrencyRatesDto dto = new CurrencyRatesDto();
        dto.setCurrency("Test Currency");
        dto.setCode("TST");
        dto.setBid(BigDecimal.valueOf(1.5));
        dto.setAsk(BigDecimal.valueOf(2.1));

        //when
        rabbitTemplate.convertAndSend("rates_queue", dto);

        //then
        CurrencyRatesDto received = (CurrencyRatesDto) rabbitTemplate.receiveAndConvert("rates_queue", 1000);
        assertThat(received.getCurrency()).isEqualTo("Test Currency");
        assertThat(received.getCode()).isEqualTo("TST");
        assertThat(received.getBid()).isEqualTo(BigDecimal.valueOf(1.5));
        assertThat(received.getAsk()).isEqualTo(BigDecimal.valueOf(2.1));

    }
}
