package com.example.inventory;

public final class InventoryPolicy {
    public int remaining(int available, int requested) {
        if (available < 0 || requested < 0 || requested > available) {
            throw new IllegalArgumentException("stock cannot be negative or oversold");
        }
        return available - requested;
    }
}
