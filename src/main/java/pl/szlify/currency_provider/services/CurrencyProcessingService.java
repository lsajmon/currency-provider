package pl.szlify.currency_provider.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.szlify.currency_provider.client.NbpApiClient;
import pl.szlify.currency_provider.models.CurrencyRatesDto;
import pl.szlify.currency_provider.models.CurrencyRatesTableDto;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CurrencyProcessingService {
    private final NbpApiClient nbpApiClient;
    private final CurrencyRateSender currencyRateSender;

    public void process() {
        log.info("Fetching currency rates...");
        List<CurrencyRatesTableDto> tables = nbpApiClient.getRates();
        for (CurrencyRatesTableDto table : tables) {
            for (CurrencyRatesDto rate : table.getRates()) {
                currencyRateSender.send(rate);
            }
        }
    }
}
