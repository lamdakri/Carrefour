package com.carrefour.kata.model;

import java.time.LocalDate;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class DiscountCode {

    private String code;
    private double discountPercentage;
    private Set<String> applicableCategories;
    private int maxUsage;
    private int usedCount;
    private LocalDate expiryDate;


    public boolean isValid() {
        return LocalDate.now().isBefore(expiryDate);
    }

}
