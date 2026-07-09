package org.example;

import lombok.Getter;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Getter
public class Customer extends User{
    private String deliveryAddress;
    private List<Order> orders;

    public Customer(
            int id,
            String ref,
            String firstName,
            String lastName,
            String email,
            String password,
            String phone,
            UserStatus status,
            String deliveryAddress
    ) {
        super(id, ref, firstName, lastName, email, password, phone, status);
        this.deliveryAddress = deliveryAddress;
    }

    public List<Order> getRecentOrder() {
        return orders.stream()
                .sorted(Comparator.comparing(Order::getUpdatedAt).reversed())
                .collect(Collectors.toList());
    }
}
