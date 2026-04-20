package com.inditex.prices.infrastructure.config;

import com.inditex.prices.domain.port.in.FindPriceUseCase;
import com.inditex.prices.domain.port.out.PriceRepositoryPort;
import com.inditex.prices.domain.service.PriceService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public FindPriceUseCase findPriceUseCase(PriceRepositoryPort priceRepositoryPort) {
        return new PriceService(priceRepositoryPort);
    }
}
