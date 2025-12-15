import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        Product motherboard = new Product("Gigabyte AORUS ELITE AX B650M ICE", 200.0, 1);
        Product ram = new Product("XPG Lancer 32GB 6000MT/s CL36", 2348.0, 1);
        Product cpu = new Product("AMD Ryzen 5 9600X", 200.0, 1);
        Product gpu = new Product("AMD Radeon RX 9060 XT", 400.0, 1);

        cart.addProduct(motherboard);
        cart.addProduct(ram);
        cart.addProduct(cpu);
        cart.addProduct(gpu);

        Product freeCable = new Product("USB-C Cable", 15.0, 1);

        List<Promotion> promotions = Arrays.asList(
                new DiscountByValuePromotion(1500.0),
                new BuyNGetFreePromotion(3),
                new FreeItemByValuePromotion(2000.0, freeCable),
                new PercentageDiscountPromotion("XPG Lancer 32GB 6000MT/s CL36", 0.10));

        cart.setPromotions(promotions);

        cart.displayCartContents();
        double finalTotal = cart.calculateTotalDue();

        System.out.println("\nCart After Promo:");
        cart.displayCartContents();
        double orderValue = cart.calculateOrderValue();
        System.out.printf("Original Total: %.2f EUR\n", orderValue);
        System.out.printf("Total Discounts Applied: %.2f EUR\n", orderValue - finalTotal);
        System.out.printf("**TOTAL DUE: %.2f EUR**\n", finalTotal);
        System.out.println("---------------------------------");

        System.out.println("\n--- Cheapest / Most Expensive Products ---");
        System.out.println("Cheapest Product: " + cart.findExtremumProduct(true));
        System.out.println("Most Expensive Product: " + cart.findExtremumProduct(false));

        System.out.println("\n--- Top N Products ---");
        int n = 2;
        System.out.println("Top " + n + " Cheapest: "
                + cart.findNExtremumProducts(n, true).stream().map(Product::getName).collect(Collectors.joining(", ")));
        System.out.println("Top " + n + " Most Expensive: " + cart.findNExtremumProducts(n, false).stream()
                .map(Product::getName).collect(Collectors.joining(", ")));

        System.out.println("\n--- Sorted Products ---");
        System.out.println("By Name (asc):");
        cart.getSortedProducts(false, true)
                .forEach(p -> System.out.printf("  [Price: %.2f, Name: %s]\n", p.getPrice(), p.getName()));
        System.out.println("By Price (desc):");
        cart.getSortedProducts(true, false)
                .forEach(p -> System.out.printf("  [Price: %.2f, Name: %s]\n", p.getPrice(), p.getName()));
    }
}
