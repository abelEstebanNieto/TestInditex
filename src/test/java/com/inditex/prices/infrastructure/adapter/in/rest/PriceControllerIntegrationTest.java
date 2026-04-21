package com.inditex.prices.infrastructure.adapter.in.rest;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PriceControllerIntegrationTest {

    private static final String PRICES_ENDPOINT = "/api/prices";
    private static final String PRODUCT_ID = "35455";
    private static final String BRAND_ID = "1";

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Test 1: peticion a las 10:00 del dia 14 - debe retornar tarifa 1, precio 35.50")
    void shouldReturnPriceList1_whenRequestAt10OnDay14() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.productId").value(35455))
                .andExpect(jsonPath("$.brandId").value(1))
                .andExpect(jsonPath("$.priceList").value(1))
                .andExpect(jsonPath("$.startDate").value("2020-06-14T00:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59"))
                .andExpect(jsonPath("$.price").value(35.50));
    }

    @Test
    @DisplayName("Test 2: peticion a las 16:00 del dia 14 - debe retornar tarifa 2, precio 25.45")
    void shouldReturnPriceList2_whenRequestAt16OnDay14() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T16:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.productId").value(35455))
                .andExpect(jsonPath("$.brandId").value(1))
                .andExpect(jsonPath("$.priceList").value(2))
                .andExpect(jsonPath("$.startDate").value("2020-06-14T15:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-06-14T18:30:00"))
                .andExpect(jsonPath("$.price").value(25.45));
    }

    @Test
    @DisplayName("Test 3: peticion a las 21:00 del dia 14 - debe retornar tarifa 1, precio 35.50")
    void shouldReturnPriceList1_whenRequestAt21OnDay14() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T21:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.productId").value(35455))
                .andExpect(jsonPath("$.brandId").value(1))
                .andExpect(jsonPath("$.priceList").value(1))
                .andExpect(jsonPath("$.startDate").value("2020-06-14T00:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59"))
                .andExpect(jsonPath("$.price").value(35.50));
    }

    @Test
    @DisplayName("Test 4: peticion a las 10:00 del dia 15 - debe retornar tarifa 3, precio 30.50")
    void shouldReturnPriceList3_whenRequestAt10OnDay15() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-15T10:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.productId").value(35455))
                .andExpect(jsonPath("$.brandId").value(1))
                .andExpect(jsonPath("$.priceList").value(3))
                .andExpect(jsonPath("$.startDate").value("2020-06-15T00:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-06-15T11:00:00"))
                .andExpect(jsonPath("$.price").value(30.50));
    }

    @Test
    @DisplayName("Test 5: peticion a las 21:00 del dia 16 - debe retornar tarifa 4, precio 38.95")
    void shouldReturnPriceList4_whenRequestAt21OnDay16() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-16T21:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.productId").value(35455))
                .andExpect(jsonPath("$.brandId").value(1))
                .andExpect(jsonPath("$.priceList").value(4))
                .andExpect(jsonPath("$.startDate").value("2020-06-15T16:00:00"))
                .andExpect(jsonPath("$.endDate").value("2020-12-31T23:59:59"))
                .andExpect(jsonPath("$.price").value(38.95));
    }

    @Test
    @DisplayName("Debe retornar 404 cuando no se encuentra un precio aplicable")
    void shouldReturn404_whenNoPriceFound() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2019-01-01T00:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").exists());
    }

    @Test
    @DisplayName("Debe retornar 400 cuando falta el parametro applicationDate")
    void shouldReturn400_whenMissingApplicationDate() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Debe retornar 400 cuando falta el parametro productId")
    void shouldReturn400_whenMissingProductId() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("brandId", BRAND_ID))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Debe retornar 400 cuando falta el parametro brandId")
    void shouldReturn400_whenMissingBrandId() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("productId", PRODUCT_ID))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Debe retornar 404 para un producto que no existe")
    void shouldReturn404_whenProductDoesNotExist() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("productId", "99999")
                        .param("brandId", BRAND_ID))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Debe retornar 404 para una brand que no existe")
    void shouldReturn404_whenBrandDoesNotExist() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", "99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Peticion justo al inicio del rango de tarifa 2 (15:00 dia 14) - debe retornar tarifa 2")
    void shouldReturnPriceList2_whenRequestAtExactStartOfRange() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T15:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList").value(2))
                .andExpect(jsonPath("$.price").value(25.45));
    }

    @Test
    @DisplayName("Peticion justo al final del rango de tarifa 2 (18:30 dia 14) - debe retornar tarifa 2")
    void shouldReturnPriceList2_whenRequestAtExactEndOfRange() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T18:30:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList").value(2))
                .andExpect(jsonPath("$.price").value(25.45));
    }

    @Test
    @DisplayName("Peticion justo despues del rango de tarifa 3 (11:01 dia 15) - debe retornar tarifa 1")
    void shouldReturnPriceList1_whenRequestJustAfterPriceList3Ends() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-15T11:01:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList").value(1))
                .andExpect(jsonPath("$.price").value(35.50));
    }

    @Test
    @DisplayName("Peticion al ultimo instante del dia 31 dic - debe retornar tarifa 4")
    void shouldReturnPriceList4_whenRequestAtEndOfYear() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-12-31T23:59:59")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.priceList").value(4))
                .andExpect(jsonPath("$.price").value(38.95));
    }

    @Test
    @DisplayName("La respuesta debe contener la moneda EUR")
    void shouldReturnCurrencyEUR() throws Exception {
        mockMvc.perform(get(PRICES_ENDPOINT)
                        .param("applicationDate", "2020-06-14T10:00:00")
                        .param("productId", PRODUCT_ID)
                        .param("brandId", BRAND_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.currency").value("EUR"));
    }
}
