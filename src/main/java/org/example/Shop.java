package org.example;

import lombok.Getter;

@Getter
public class Shop extends User {
    private final String shopName;
    private final String nif;
    private final String stat;

    public Shop(
            String id,
            String ref,
            String firstName,
            String lastName,
            String email,
            String password,
            String phone,
            UserStatus status,
            String shopName,
            String nif,
            String stat
    ) {
        super(id, ref, firstName, lastName, email, password, phone, status);
        this.nif = nif;
        this.stat = stat;
        this.shopName = shopName;
    }
}
