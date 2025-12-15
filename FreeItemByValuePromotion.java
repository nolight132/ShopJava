import java.util.List;

public class FreeItemByValuePromotion implements Promotion {
    private final double requiredOrderValue;
    private final Product freeGift;

    public FreeItemByValuePromotion(double requiredOrderValue, Product freeGift) {
        this.requiredOrderValue = requiredOrderValue;
        this.freeGift = freeGift;
        this.freeGift.setQuantity(1);
    }

    @Override
    public double apply(List<Product> products, double orderValue) {
        if (orderValue > requiredOrderValue) {
            boolean giftExists = products.stream()
                    .anyMatch(p -> p.getName().equals(freeGift.getName()));

            if (!giftExists) {
                products.add(new Product(freeGift.getName() + " (FREE)", 0.0, 1));
                System.out.printf("Value > %.2f triggered: Free item (%s) added to cart. \n",
                        requiredOrderValue, freeGift.getName());
            }
        }
        return 0;
    }
}
