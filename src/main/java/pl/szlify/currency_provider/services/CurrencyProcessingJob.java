package pl.szlify.currency_provider.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CurrencyProcessingJob {

    private final CurrencyProcessingService currencyProcessingService;

    @Scheduled(cron = "${currency.processing.cron}")
    public void startProcessing() {
        log.info("Currency processing starting...");
        currencyProcessingService.process();
    }

}
