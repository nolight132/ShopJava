public class Product implements Comparable<Product> {
    private final String name;
    private final double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        if (price < 0 || quantity < 0) {
            throw new IllegalArgumentException("Quantity and price cannot be negative.");
        }
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return String.format("%s (%.2f EUR) x %d", name, price, quantity);
    }

    @Override
    public int compareTo(Product other) {
        int priceComparison = Double.compare(other.price, this.price);
        if (priceComparison != 0) {
            return priceComparison;
        }
        return this.name.compareTo(other.name);
    }
}
