package pl.szlify.currency_provider.models;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class CurrencyRatesTableDto {
    private String table;
    private String no;
    private LocalDate tradingDate;
    private LocalDate effectiveDate;
    private List<CurrencyRatesDto> rates;
}
