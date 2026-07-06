package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@AllArgsConstructor
@Getter
public class PriceHistory {
    private String id;
    private BigDecimal price;
    private Instant effectiveFrom;
}
