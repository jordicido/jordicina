package edu.iesmre.up3.dawshop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderServiceTest {
    private final OrderService service = new OrderService();

    @Test
    void appliesVatWithoutDiscount() {
        assertEquals(48.40, service.calc(20.0, 2), 0.000001);
    }

    @Test
    void doesNotApplyDiscountBelowThreshold() {
        assertEquals(120.9879, service.calc(99.99, 1), 0.000001);
    }

    @Test
    void appliesDiscountAtThreshold() {
        assertEquals(108.90, service.calc(50.0, 2), 0.000001);
    }

    @Test
    void appliesDiscountAboveThreshold() {
        assertEquals(130.68, service.calc(60.0, 2), 0.000001);
    }
}
