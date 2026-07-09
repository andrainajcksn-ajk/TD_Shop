package org.example;

import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;

@Getter
public class CardPayment extends Payment {
    private final String cardNumber;
    private final Date expirationDate;
    private final String cvc;
    private final String bankCompany;

    public CardPayment(
            String id, BigDecimal amountPaid, Instant createdAt, PaymentStatus status,
            String cardNumber, Date expirationDate, String cvc, String bankCompany
    ) {
        super(id, amountPaid, createdAt, status);
        this.cardNumber = cardNumber;
        this.bankCompany = bankCompany;
        this.expirationDate = expirationDate;
        this.cvc = cvc;
    }

    private boolean isExpired() {
        Date now = new Date();
        return this.expirationDate.before(now);
    }
}
