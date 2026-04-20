package com.inditex.prices.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface JpaPriceRepository extends JpaRepository<PriceEntity, Long> {

    @Query(value = "SELECT * FROM PRICES p " +
            "WHERE p.BRAND_ID = :brandId " +
            "AND p.PRODUCT_ID = :productId " +
            "AND p.START_DATE <= :applicationDate " +
            "AND p.END_DATE >= :applicationDate " +
            "ORDER BY p.PRIORITY DESC " +
            "LIMIT 1", nativeQuery = true)
    Optional<PriceEntity> findApplicablePrice(
            @Param("brandId") Long brandId,
            @Param("productId") Long productId,
            @Param("applicationDate") LocalDateTime applicationDate);
}
