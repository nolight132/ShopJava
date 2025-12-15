import java.util.List;

public class PercentageDiscountPromotion implements Promotion {
    private final String targetProductName;
    private final double discountRate;

    public PercentageDiscountPromotion(String targetProductName, double discountRate) {
        this.targetProductName = targetProductName;
        if (discountRate <= 0 || discountRate >= 1.0) {
            throw new IllegalArgumentException("Discount rate must be between 0 and 1.");
        }
        this.discountRate = discountRate;
    }

    @Override
    public double apply(List<Product> products, double orderValue) {
        double totalDiscount = 0;

        for (Product product : products) {
            if (product.getName().equals(targetProductName)) {
                double productOriginalPrice = product.getPrice() * product.getQuantity();
                double discount = productOriginalPrice * discountRate;
                totalDiscount += discount;

                System.out.printf("%% Discount on product (%s) triggered: %.0f%% off. \n",
                        targetProductName, discountRate * 100);
            }
        }
        return totalDiscount;
    }
}
