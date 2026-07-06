package org.example;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@AllArgsConstructor
@Getter
public class Order {
    private String id;
    private Instant createdAt;
    private Instant updatedAt;
}
