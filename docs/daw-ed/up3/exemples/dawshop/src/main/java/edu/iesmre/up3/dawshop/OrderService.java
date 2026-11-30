package edu.iesmre.up3.dawshop;

/**
 * Calcula imports segons les regles didàctiques de DAWShop.
 */
public final class OrderService {
    private static final double DISCOUNT_THRESHOLD = 100.0;
    private static final double DISCOUNT_RATE = 0.10;
    private static final double VAT_RATE = 0.21;

    /**
     * Calcula l'import final aplicant el descompte abans de l'IVA.
     *
     * @param unitPrice preu unitari no negatiu en els casos del contracte
     * @param quantity quantitat positiva en els casos del contracte
     * @return import final amb IVA i sense arredoniment explícit
     */
    public double calc(double unitPrice, int quantity) {
        double subtotal = unitPrice * quantity;
        double discountedSubtotal = applyDiscount(subtotal);
        return addVat(discountedSubtotal);
    }

    private double applyDiscount(double subtotal) {
        if (subtotal >= DISCOUNT_THRESHOLD) {
            return subtotal - subtotal * DISCOUNT_RATE;
        }
        return subtotal;
    }

    private double addVat(double amount) {
        return amount + amount * VAT_RATE;
    }
}
