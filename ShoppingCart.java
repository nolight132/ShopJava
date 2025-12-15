import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ShoppingCart {
    private final List<Product> products;
    private List<Promotion> activePromotions;

    public ShoppingCart() {
        this.products = new ArrayList<>();
        this.activePromotions = new ArrayList<>();
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public void setPromotions(List<Promotion> promotions) {
        this.activePromotions = promotions;
    }

    public double calculateOrderValue() {
        return products.stream()
                .mapToDouble(p -> p.getPrice() * p.getQuantity())
                .sum();
    }

    public double calculateTotalDue() {
        double orderValue = calculateOrderValue();
        double totalDiscount = 0;

        for (Promotion promotion : activePromotions) {
            totalDiscount += promotion.apply(this.products, orderValue);
        }

        double totalDue = orderValue - totalDiscount;
        return Math.max(0, totalDue);
    }

    public Product findExtremumProduct(boolean findCheapest) {
        if (products.isEmpty())
            return null;

        Comparator<Product> comparator = Comparator.comparingDouble(Product::getPrice);
        return findCheapest
                ? products.stream().min(comparator).get()
                : products.stream().max(comparator).get();
    }

    public List<Product> findNExtremumProducts(int n, boolean findCheapest) {
        if (products.isEmpty() || n <= 0)
            return Collections.emptyList();

        Comparator<Product> comparator = Comparator.comparingDouble(Product::getPrice);

        List<Product> sortedList = products.stream()
                .sorted(findCheapest ? comparator : comparator.reversed())
                .collect(Collectors.toList());

        return sortedList.subList(0, Math.min(n, sortedList.size()));
    }

    public List<Product> getSortedProducts(boolean byPrice, boolean ascending) {
        Comparator<Product> comparator = byPrice
                ? Comparator.comparingDouble(Product::getPrice)
                : Comparator.comparing(Product::getName);

        List<Product> sortedList = products.stream()
                .sorted(comparator)
                .collect(Collectors.toList());

        if (!ascending) {
            Collections.reverse(sortedList);
        }
        return sortedList;
    }

    public void displayCartContents() {
        System.out.println("\n--- Cart ---");
        if (products.isEmpty()) {
            System.out.println("The cart is empty.");
            return;
        }

        List<Product> displayedProducts = getSortedProducts(true, false);
        for (Product p : displayedProducts) {
            System.out.println(p);
        }
        System.out.println("-----------------------------");
        System.out.printf("SUBTOTAL (Before Promo): %.2f EUR\n", calculateOrderValue());
    }
}
