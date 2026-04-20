package com.inditex.prices.domain.port.in;

import com.inditex.prices.domain.model.Price;

import java.time.LocalDateTime;
import java.util.Optional;

public interface FindPriceUseCase {

    Optional<Price> findPrice(LocalDateTime applicationDate, Long productId, Long brandId);
}
