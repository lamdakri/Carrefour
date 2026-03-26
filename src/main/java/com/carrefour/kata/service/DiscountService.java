package com.carrefour.kata.service;

import com.carrefour.kata.model.Product;
import java.util.List;

public interface DiscountService {

    List<Product> applyDiscount(String code, String userId, List<Product> cartProducts);

}
