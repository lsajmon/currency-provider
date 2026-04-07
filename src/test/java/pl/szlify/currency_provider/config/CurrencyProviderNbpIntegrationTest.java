package pl.szlify.currency_provider.config;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.util.TestPropertyValues;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import pl.szlify.currency_provider.models.CurrencyRatesDto;
import pl.szlify.currency_provider.services.CurrencyProcessingService;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Import(RabbitTestConfiguration.class)
@AutoConfigureWireMock(port = 9999)
class CurrencyProviderNbpIntegrationTest {

    @Autowired
    private CurrencyProcessingService currencyProcessingService;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Test
    void shouldFetchFromFakeNbpApiAndSendToQueue() {
        // when
        currencyProcessingService.process();

        // then
        CurrencyRatesDto received = (CurrencyRatesDto) rabbitTemplate.receiveAndConvert("rates_queue", 5000);
        assertThat(received).isNotNull();
        assertThat(received.getCode()).isEqualTo("EUR");
        assertThat(received.getCurrency()).isEqualTo("euro");
        assertThat(received.getBid()).isEqualByComparingTo("4.2345");
    }
//    static class Initializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {
//        @Override public void initialize(ConfigurableApplicationContext context) {
//            TestPropertyValues.of( "nbp.api.base-url=http://localhost:9561", "nbp.api.rates-url=/tables/c/" ).applyTo(context.getEnvironment());
//        }
//    }

}
