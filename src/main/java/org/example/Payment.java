package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@AllArgsConstructor
@Getter
public class Payment {
    private String id;
    private BigDecimal amountPaid;
    private Instant createdAt;
    private PaymentStatus status;
}
