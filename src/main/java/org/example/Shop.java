package org.example;

import lombok.Getter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Getter
public class Shop extends User {
    private final String shopName;
    private final String nif;
    private final String stat;
    private List<Product> products;

    public Shop(
            int id,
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

    public List<Product> filterProductsBy(ProductCategory category, BigDecimal minPrice, BigDecimal maxPrice) {
        List<Product> result = new ArrayList<>();
        for (Product prdct : products) {
            var matchesCategory = (category == null || prdct.getCategory() == category);
            var matchesMinPrice = (minPrice == null || prdct.getCurrentPrice().compareTo(minPrice) >= 0);
            var matchesMaxPrice = (maxPrice == null ||prdct.getCurrentPrice().compareTo(maxPrice) <= 0);
            if (matchesCategory && matchesMinPrice && matchesMaxPrice) {
                result.add(prdct);
            }
        }
        return result;
    }
}
