package com.carrefour.kata.controller;

import com.carrefour.kata.dto.DiscountResponse;
import com.carrefour.kata.model.DiscountCode;
import com.carrefour.kata.model.Product;
import com.carrefour.kata.service.DiscountService;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/discount")
public class DiscountController {


    private final DiscountService discountService;

    public DiscountController(DiscountService discountService) {
        this.discountService = discountService;
    }

    @PostMapping("/apply")
    public DiscountResponse applyDiscount(@RequestParam String code,
        @RequestParam String userId,
        @RequestBody List<Product> cartProducts) {

        List<Product> products = discountService.applyDiscount(code, userId, cartProducts);
        return new DiscountResponse(products);
    }



}
