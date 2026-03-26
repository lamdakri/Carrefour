package com.carrefour.kata.dto;

import com.carrefour.kata.model.Product;
import java.util.List;
import lombok.Data;
import lombok.Getter;

@Data
public class DiscountResponse {

    private List<Product> products;
    private double total;

    public DiscountResponse(List<Product> products) {
        this.products = products;
        this.total = products.stream()
            .mapToDouble(Product::getFinalPrice)
            .sum();
    }

}
