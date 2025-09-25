//Client: interacts only with the Target Interface (Price)

import java.util.Scanner;

public class Ecommerce {
    public static void main(String[] args) {
        Scanner  scanner = new Scanner(System.in); // scanner for user input

        System.out.println("Enter price in KZT: ");
        double priceInUSD = scanner.nextDouble();

        System.out.println("Enter target currency(USD, EUR, GBP, KZT, JPY): ");
        String currency = scanner.next();

        // Create adaptee with price in KZT
        KZTPricing usdPricing = new KZTPricing(priceInUSD);
        // Create adapter (bridge between KZT pricing and requested currency)
        Price adapter = new CurrencyAdapter(usdPricing, currency);

        // Display the converted price in the requested currency
        System.out.printf("Converted Price: %.2f %s%n", adapter.getPrice(), adapter.getCurrency());
    }
}