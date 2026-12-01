package com.example.inventory;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InventoryPolicyTest {
    private final InventoryPolicy policy = new InventoryPolicy();
    @Test void reservesRequestedStock() { assertEquals(7, policy.remaining(10, 3)); }
    @Test void exactStockCanBeReserved() { assertEquals(0, policy.remaining(3, 3)); }
    @Test void oversellingIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> policy.remaining(2, 3));
    }
}
