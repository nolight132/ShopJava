import java.util.List;

public class DiscountByValuePromotion implements Promotion {
    private final double requiredOrderValue;
    private static final double DISCOUNT_RATE = 0.05;

    public DiscountByValuePromotion(double requiredOrderValue) {
        this.requiredOrderValue = requiredOrderValue;
    }

    @Override
    public double apply(List<Product> products, double orderValue) {
        if (orderValue > requiredOrderValue) {
            System.out.printf("Value > %.2f triggered: 5%% discount applied. \n", requiredOrderValue);
            return orderValue * DISCOUNT_RATE;
        }
        return 0;
    }
}
