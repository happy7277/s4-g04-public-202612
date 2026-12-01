package com.example.order;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTotalTest {
    private final OrderTotal total = new OrderTotal();
    @Test void calculatesExactDecimalTotal() {
        assertEquals(new BigDecimal("37.50"), total.calculate(new BigDecimal("12.50"), 3));
    }
    @Test void zeroQuantityCostsNothing() {
        assertEquals(new BigDecimal("0.00"), total.calculate(new BigDecimal("12.50"), 0));
    }
    @Test void negativeQuantityIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> total.calculate(BigDecimal.ONE, -1));
    }
}
