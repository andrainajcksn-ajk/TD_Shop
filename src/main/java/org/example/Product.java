package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class Product {
    private String id;
    private String name;
    private String description;
    private Instant createdAt;
    private ProductCategory category;
}
