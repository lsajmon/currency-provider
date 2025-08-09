package pl.szlify.currency_provider.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class CorrencyProcessingJobTest {

    @Mock
    private CurrencyProcessingService currencyProcessingService;

    @InjectMocks
    private CurrencyProcessingJob currencyProcessingJob;

    @Test
    void shouldTriggerProcessingSchedule(){

        //when
        currencyProcessingJob.startProcessing();

        //then
        verify(currencyProcessingService, times(1)).process();
    }

}
