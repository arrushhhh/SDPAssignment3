//Adaptee: the class with an incompatible interface (only works with KZT)

public class KZTPricing {
    private double amount;

    // Constructor initializes the amount in KZT
    public KZTPricing(double amount) {
        this.amount = amount;
    }

    // Provides the raw amount in KZT
    public double getAmountInKZT() {
        return amount;
    }
}
