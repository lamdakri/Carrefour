package com.carrefour.kata.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.carrefour.kata.model.Product;
import com.carrefour.kata.service.DiscountService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class DiscountControllerTest {

    @Test
    void shouldApplyDiscountEndpoint() throws Exception {

        DiscountService service = Mockito.mock(DiscountService.class);

        DiscountController controller = new DiscountController(service);

        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        List<Product> products = List.of(new Product());

        Mockito.when(service.applyDiscount(Mockito.any(), Mockito.any(), Mockito.any()))
            .thenReturn(products);

        mockMvc.perform(post("/api/discount/apply")
                .param("code", "SPRING10")
                .param("userId", "user1")
                .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                .content(new ObjectMapper().writeValueAsString(products)))
            .andExpect(status().isOk());
    }
}