package ua.railway.patterns.strategies;

public class StudentPricingStrategy implements PricingStrategy {
    // Refactoring: Replace Magic Number with Constant
    private static final double DISCOUNT_FACTOR = 0.5;

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * DISCOUNT_FACTOR;
    }
}