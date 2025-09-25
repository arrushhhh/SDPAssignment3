//Target Interface: defines the operations that clients expect.

public interface Price {
    double getPrice(); // Returns the price in the target currency
    String getCurrency();
}
