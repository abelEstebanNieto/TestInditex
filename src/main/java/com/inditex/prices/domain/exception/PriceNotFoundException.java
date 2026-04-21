package com.inditex.prices.domain.exception;

public class PriceNotFoundException extends RuntimeException {

    public PriceNotFoundException(Long brandId, Long productId, String applicationDate) {
        super(String.format("No price found for brandId=%d, productId=%d, date=%s",
                brandId, productId, applicationDate));
    }
}
