package com.carrefour.kata.service;

import static org.junit.jupiter.api.Assertions.*;

import com.carrefour.kata.model.Product;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DiscountServiceImplTest {

    private DiscountServiceImpl discountService;

    @BeforeEach
    void setUp() {
        discountService = new DiscountServiceImpl();
    }

    @Test
    void shouldApplyDiscountToEligibleProducts() {

        List<Product> products = List.of(
            createProduct("1", "Laptop", "Electronics", 1000),
            createProduct("2", "Milk", "Food", 10)
        );

        List<Product> result = discountService.applyDiscount("SPRING10", "user1", products);

        assertEquals(900, result.get(0).getFinalPrice());
        assertEquals(10, result.get(1).getFinalPrice());
    }

    @Test
    void shouldThrowExceptionWhenCodeNotFound() {

        List<Product> products = List.of(
            createProduct("1", "Laptop", "Electronics", 1000)
        );

        Exception ex = assertThrows(IllegalArgumentException.class, () ->
            discountService.applyDiscount("INVALID", "user1", products)
        );

        assertEquals("Discount code not found", ex.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenCodeExpired() {

        discountService = new DiscountServiceImpl() {
            {
                this.applyDiscount("SPRING10", "user", List.of());
            }
        };

        List<Product> products = List.of(
            createProduct("1", "Laptop", "Electronics", 1000)
        );


        DiscountServiceImpl service = new DiscountServiceImpl();
        service.getDiscountStore().get("SPRING10").setExpiryDate(java.time.LocalDate.now().minusDays(1));

        Exception ex = assertThrows(IllegalArgumentException.class, () ->
            service.applyDiscount("SPRING10", "user1", products)
        );

        assertEquals("Discount code expired", ex.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenUsageLimitReached() {

        DiscountServiceImpl service = new DiscountServiceImpl();
        service.getDiscountStore().get("SPRING10").setMaxUsage(1);
        service.getDiscountStore().get("SPRING10").setUsedCount(1);

        List<Product> products = List.of(
            createProduct("1", "Laptop", "Electronics", 1000)
        );

        Exception ex = assertThrows(IllegalArgumentException.class, () ->
            service.applyDiscount("SPRING10", "user1", products)
        );

        assertEquals("Discount code usage limit reached", ex.getMessage());
    }

    @Test
    void shouldCalculateCorrectTotalAfterDiscount() {

        List<Product> products = List.of(
            createProduct("1", "Laptop", "Electronics", 1000),
            createProduct("2", "Book", "Books", 100)
        );

        List<Product> result = discountService.applyDiscount("SPRING10", "user1", products);

        double total = result.stream()
            .mapToDouble(Product::getFinalPrice)
            .sum();

        assertEquals(990, total);
    }

    private Product createProduct(String id, String name, String category, double price) {
        Product p = new Product();
        p.setId(id);
        p.setName(name);
        p.setCategory(category);
        p.setPrice(price);
        return p;
    }
}