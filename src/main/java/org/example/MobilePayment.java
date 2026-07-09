package org.example;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
public class MobilePayment extends Payment {
    private final String transactionRef;
    private final String phone;

    public MobilePayment(
            String id, BigDecimal amountPaid, Instant createdAt, PaymentStatus status,
            String transactionRef, String phone
            ) {
        super(id, amountPaid, createdAt, status);
        this.transactionRef = getTransactionRef();
        this.phone = getPhone();
    }
}
