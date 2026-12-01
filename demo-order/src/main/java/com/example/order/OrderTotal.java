package com.example.order;

import java.math.BigDecimal;
import java.util.Objects;

public final class OrderTotal {
    public BigDecimal calculate(BigDecimal unitPrice, int quantity) {
        Objects.requireNonNull(unitPrice, "unitPrice");
        if (unitPrice.signum() < 0 || quantity < 0) {
            throw new IllegalArgumentException("price and quantity must be non-negative");
        }
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
