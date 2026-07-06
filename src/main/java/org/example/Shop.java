package org.example;

import lombok.Getter;

@Getter
public class Shop extends User {
    private String shopName;
    private String nif;
    private String stat;

    public Shop(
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
        this.nif = nif;
        this.stat = stat;
        this.shopName = shopName;
    }
}
