package com.carrefour.kata.model;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DiscountUsage {

    private String code;
    private String userId;
    private LocalDateTime appliedAt;

}
