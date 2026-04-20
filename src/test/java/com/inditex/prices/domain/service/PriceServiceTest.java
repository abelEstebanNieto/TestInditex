package com.inditex.prices.domain.service;

import com.inditex.prices.domain.model.Price;
import com.inditex.prices.domain.port.out.PriceRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PriceServiceTest {

    @Mock
    private PriceRepositoryPort priceRepositoryPort;

    @InjectMocks
    private PriceService priceService;

    @Test
    void shouldReturnPrice_whenRepositoryFindsOne() {
        var date = LocalDateTime.of(2020, 6, 14, 10, 0);
        var expected = new Price(1L, date, date.plusMonths(6), 1, 35455L, new BigDecimal("35.50"), "EUR");
        when(priceRepositoryPort.findApplicablePrice(date, 35455L, 1L)).thenReturn(Optional.of(expected));

        Optional<Price> result = priceService.findPrice(date, 35455L, 1L);

        assertThat(result).isPresent();
        assertThat(result.get().productId()).isEqualTo(35455L);
        assertThat(result.get().brandId()).isEqualTo(1L);
        assertThat(result.get().priceList()).isEqualTo(1);
        assertThat(result.get().price()).isEqualByComparingTo("35.50");
        verify(priceRepositoryPort).findApplicablePrice(date, 35455L, 1L);
    }

    @Test
    void shouldReturnEmpty_whenRepositoryFindsNothing() {
        var date = LocalDateTime.of(2019, 1, 1, 0, 0);
        when(priceRepositoryPort.findApplicablePrice(date, 35455L, 1L)).thenReturn(Optional.empty());

        Optional<Price> result = priceService.findPrice(date, 35455L, 1L);

        assertThat(result).isEmpty();
    }
}
