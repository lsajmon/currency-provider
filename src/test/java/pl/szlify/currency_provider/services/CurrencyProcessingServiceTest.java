package pl.szlify.currency_provider.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import pl.szlify.currency_provider.client.NbpApiClient;
import pl.szlify.currency_provider.models.CurrencyRatesDto;
import pl.szlify.currency_provider.models.CurrencyRatesTableDto;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CurrencyProcessingServiceTest {

    @Mock
    private NbpApiClient nbpApiClient;
    @Mock
    private CurrencyRateSender currencyRateSender;
    @InjectMocks
    private CurrencyProcessingService currencyProcessingService;

    @Test
    void shouldProcessAndSendAllRates(){

        //given
        CurrencyRatesDto usd = new CurrencyRatesDto();
        usd.setCurrency("US Dollar");
        usd.setCode("USD");
        usd.setBid(BigDecimal.valueOf(3.6));
        usd.setAsk(BigDecimal.valueOf(3.8));

        CurrencyRatesTableDto table = new CurrencyRatesTableDto();
        table.setRates(List.of(usd));

        when(nbpApiClient.getRates()).thenReturn(List.of(table));

        //when
        currencyProcessingService.process();

        //then
        verify(currencyRateSender, times(1)).send(usd);
    }

    @Test
    void shouldNotProcessWhenNoRatesReturned(){
        //given
        when(nbpApiClient.getRates()).thenReturn(Collections.emptyList());

        //when
        currencyProcessingService.process();

        //then
        verify(currencyRateSender, never()).send(any());
    }
}
