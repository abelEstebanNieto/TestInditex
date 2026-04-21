package com.inditex.prices.infrastructure.adapter.out.persistence;

import com.inditex.prices.domain.model.Price;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class PriceMapperTest {

    @Test
    void shouldMapEntityToDomain() throws Exception {
        PriceEntity entity = buildEntity(1L, 35455L,
                LocalDateTime.of(2020, 6, 14, 0, 0),
                LocalDateTime.of(2020, 12, 31, 23, 59, 59),
                1, 0, new BigDecimal("35.50"), "EUR");

        Price result = PriceMapper.toDomain(entity);

        assertThat(result.brandId()).isEqualTo(1L);
        assertThat(result.productId()).isEqualTo(35455L);
        assertThat(result.priceList()).isEqualTo(1);
        assertThat(result.price()).isEqualByComparingTo("35.50");
        assertThat(result.currency()).isEqualTo("EUR");
        assertThat(result.startDate()).isEqualTo(LocalDateTime.of(2020, 6, 14, 0, 0));
        assertThat(result.endDate()).isEqualTo(LocalDateTime.of(2020, 12, 31, 23, 59, 59));
    }

    private PriceEntity buildEntity(Long brandId, Long productId,
                                     LocalDateTime startDate, LocalDateTime endDate,
                                     Integer priceList, Integer priority,
                                     BigDecimal price, String currency) throws Exception {
        PriceEntity entity = new PriceEntity();
        setField(entity, "brandId", brandId);
        setField(entity, "productId", productId);
        setField(entity, "startDate", startDate);
        setField(entity, "endDate", endDate);
        setField(entity, "priceList", priceList);
        setField(entity, "priority", priority);
        setField(entity, "price", price);
        setField(entity, "currency", currency);
        return entity;
    }

    private void setField(Object obj, String fieldName, Object value) throws Exception {
        Field field = obj.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(obj, value);
    }
}
