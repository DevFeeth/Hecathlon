package com.spring.henallux.hecathlon.model;

import java.util.List;

public enum OrderStatus {
    PENDING_PAYMENT,
    CONFIRMED,
    PREPARED,
    SHIPPED,
    DELIVERED,
    CANCELLED;

    public static final List<OrderStatus> TRACKING_STEPS = List.of(CONFIRMED, PREPARED, SHIPPED, DELIVERED);

    public boolean isPending() { return this == PENDING_PAYMENT; }

    public boolean isPaid() { return !isPending() && this != CANCELLED; }

    public boolean isInProgress() { return isPaid() && this != DELIVERED; }

    public int getStep() { return ordinal(); }
}
