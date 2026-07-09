package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;

@AllArgsConstructor
@Getter
public class OrderItem {
    private int id;
    private int quantity;
    private Product product;

    public BigDecimal getTotalItemPrice() {
        BigDecimal prices = product.getCurrentPrice();
        var priceCalcul = prices.multiply(new BigDecimal(quantity));
        return priceCalcul;
    }
}
