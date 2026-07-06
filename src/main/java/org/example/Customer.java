package org.example;

import lombok.Getter;

@Getter
public class Customer extends User{
    private String deliveryAddress;

    public Customer(
            String id,
            String ref,
            String firstName,
            String lastName,
            String email,
            String password,
            String phone,
            UserStatus status
    ) {
        super(id, ref, firstName, lastName, email, password, phone, status);
        this.deliveryAddress = deliveryAddress;
    }
}
