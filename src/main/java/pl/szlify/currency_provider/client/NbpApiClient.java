package pl.szlify.currency_provider.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import pl.szlify.currency_provider.models.CurrencyRatesTableDto;

import java.util.List;

@FeignClient(value = "nbpApiClient", url = "${nbp.api.base-url}")
public interface NbpApiClient {

    @GetMapping(path = "${nbp.api.rates-url}")
    List<CurrencyRatesTableDto> getRates();

}
