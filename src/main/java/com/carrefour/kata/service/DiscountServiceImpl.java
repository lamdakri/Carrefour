package com.carrefour.kata.service;

import com.carrefour.kata.model.DiscountCode;
import com.carrefour.kata.model.DiscountUsage;
import com.carrefour.kata.model.Product;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Getter
@Service
public class DiscountServiceImpl implements DiscountService {

    private final Map<String, DiscountCode> discountStore = new HashMap<>();
    private final List<DiscountUsage> usageHistory = new ArrayList<>();

    public DiscountServiceImpl() {
        DiscountCode promo = new DiscountCode();
        promo.setCode("SPRING10");
        promo.setDiscountPercentage(10);
        promo.setApplicableCategories(Set.of("Electronics", "Books"));
        promo.setMaxUsage(5);
        promo.setUsedCount(0);
        promo.setExpiryDate(LocalDate.now().plusDays(7));

        discountStore.put(promo.getCode(), promo);
    }

    @Override
    public List<Product> applyDiscount(String code, String userId, List<Product> cartProducts) {

        DiscountCode discount = discountStore.get(code);
        if (discount == null) throw new IllegalArgumentException("Discount code not found");

        // Expiration
        if (discount.getExpiryDate() != null && LocalDate.now().isAfter(discount.getExpiryDate())) {
            throw new IllegalArgumentException("Discount code expired");
        }

        // Usage max
        if (discount.getMaxUsage() > 0 && discount.getUsedCount() >= discount.getMaxUsage()) {
            throw new IllegalArgumentException("Discount code usage limit reached");
        }

        // Apply discount per product
        for (Product product : cartProducts) {
            if (discount.getApplicableCategories().contains(product.getCategory())) {

                double discountedPrice =
                    product.getPrice() * (1 - discount.getDiscountPercentage() / 100);

                product.setFinalPrice(discountedPrice);

            } else {
                product.setFinalPrice(product.getPrice());
            }
        }

        // increment usage
        discount.setUsedCount(discount.getUsedCount() + 1);

        // save history
        DiscountUsage usage = new DiscountUsage();
        usage.setCode(code);
        usage.setUserId(userId);
        usage.setAppliedAt(LocalDateTime.now());

        usageHistory.add(usage);

        return cartProducts;
    }
}
