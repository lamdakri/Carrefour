package com.carrefour.kata.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Product {

    private String id;
    private String name;
    private String Category;
    private double price;
    private double finalPrice;

    public double getFinalPrice() {
        return finalPrice == 0 ? price : finalPrice;
    }

}
