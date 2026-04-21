package com.inditex.prices.infrastructure.adapter.out.persistence;

import com.inditex.prices.domain.model.Price;
import com.inditex.prices.domain.port.out.PriceRepositoryPort;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PriceRepositoryAdapterIntegrationTest {

    @Autowired
    private PriceRepositoryPort priceRepositoryPort;

    @Test
    void shouldReturnHighestPriority_whenMultipleTariffsOverlap() {
        var date = LocalDateTime.of(2020, 6, 14, 16, 0);

        Optional<Price> result = priceRepositoryPort.findApplicablePrice(date, 35455L, 1L);

        assertThat(result).isPresent();
        assertThat(result.get().priceList()).isEqualTo(2);
        assertThat(result.get().price()).isEqualByComparingTo("25.45");
    }

    @Test
    void shouldReturnEmpty_whenNoTariffMatches() {
        var date = LocalDateTime.of(2019, 1, 1, 0, 0);

        Optional<Price> result = priceRepositoryPort.findApplicablePrice(date, 35455L, 1L);

        assertThat(result).isEmpty();
    }

    @Test
    void shouldReturnEmpty_whenProductDoesNotExist() {
        var date = LocalDateTime.of(2020, 6, 14, 10, 0);

        Optional<Price> result = priceRepositoryPort.findApplicablePrice(date, 99999L, 1L);

        assertThat(result).isEmpty();
    }

    @Test
    void shouldReturnCorrectFields_whenPriceFound() {
        var date = LocalDateTime.of(2020, 6, 14, 10, 0);

        Optional<Price> result = priceRepositoryPort.findApplicablePrice(date, 35455L, 1L);

        assertThat(result).isPresent();
        Price price = result.get();
        assertThat(price.brandId()).isEqualTo(1L);
        assertThat(price.productId()).isEqualTo(35455L);
        assertThat(price.priceList()).isEqualTo(1);
        assertThat(price.startDate()).isEqualTo(LocalDateTime.of(2020, 6, 14, 0, 0));
        assertThat(price.endDate()).isEqualTo(LocalDateTime.of(2020, 12, 31, 23, 59, 59));
        assertThat(price.price()).isEqualByComparingTo("35.50");
        assertThat(price.currency()).isEqualTo("EUR");
    }
}
