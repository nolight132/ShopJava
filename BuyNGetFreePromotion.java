import java.util.Comparator;
import java.util.List;

public class BuyNGetFreePromotion implements Promotion {
    private final int requiredQuantity;

    public BuyNGetFreePromotion(int requiredQuantity) {
        this.requiredQuantity = requiredQuantity;
    }

    @Override
    public double apply(List<Product> products, double orderValue) {
        int totalItems = products.stream()
                .mapToInt(Product::getQuantity)
                .sum();

        if (totalItems >= requiredQuantity) {
            Product cheapestProduct = products.stream()
                    .min(Comparator.comparingDouble(Product::getPrice))
                    .orElse(null);

            if (cheapestProduct != null) {
                System.out.printf("Buy %d Get Free triggered: Cheapest item (%s) is free. \n", requiredQuantity,
                        cheapestProduct.getName());
                return cheapestProduct.getPrice();
            }
        }
        return 0;
    }
}
