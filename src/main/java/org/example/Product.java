package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@Getter
public class Product {
    private int id;
    private String name;
    private String description;
    private Instant createdAt;
    private ProductCategory category;
    private List<PriceHistory> priceHistories;

    public BigDecimal getCurrentPrice() {
        return getPriceAt(Instant.now());
    }

    public BigDecimal getPriceAt(Instant t) {
        PriceHistory latest = null;
        for (PriceHistory phistory : priceHistories) {
            if (!phistory.getEffectiveFrom().isAfter(t)) {
                if (latest == null || phistory.getEffectiveFrom().isAfter(latest.getEffectiveFrom())) {
                    latest = phistory;
                }
            }
        }
        return latest.getPrice();
    }
}
