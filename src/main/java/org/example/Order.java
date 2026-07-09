package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@Getter
public class Order {
    private int id;
    private Instant createdAt;
    private Instant updatedAt;
    private Customer customer;
    private List<OrderItem> orderItems;
    private PaymentStatus status;

    public OrderItem addItem(OrderItem toAdd) {
        orderItems.add(toAdd);
        return toAdd;
    }

    public OrderItem removeItem(OrderItem item) {
        orderItems.remove(item);
        return item;
    }

    public BigDecimal getTotalCost() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : orderItems) {
            BigDecimal priceAtOrderTime = item.getProduct().getPriceAt(this.createdAt);
            total = total.add(priceAtOrderTime.multiply(BigDecimal.valueOf(item.getQuantity())));
        }
        return total;
    }

    public PaymentStatus isPaid() {
        return this.status = PaymentStatus.DONE;
    }
}
