//Adapter: implements Price (Target Interface) and uses KZTPricing (Adaptee)

public class CurrencyAdapter implements Price {
    private KZTPricing kztPricing; // reference to adaptee
    private String targetCurrency; // the currency we want to convert to

    // Constructor accepts an adaptee object and the target currency
    public CurrencyAdapter(KZTPricing usdPricing, String targetCurrency) {
        this.kztPricing = usdPricing;
        this.targetCurrency = targetCurrency.toUpperCase();
    }

    // Converts the adaptee's KZT value into the target currency
    @Override
    public double getPrice() {
        double kzt = kztPricing.getAmountInKZT();

        // Conversion rates from KZT to target currency
        switch (targetCurrency) {
            case "EUR": return kzt * 0.00156;
            case "GBP": return kzt * 0.00136;
            case "USD": return kzt * 0.00184;
            case "JPY": return kzt * 0.27243;
            case "KZT": return kzt;
            default: throw new IllegalArgumentException("Unsupported target currency: "
                    + targetCurrency);
        }
    }
    // Returns the target currency code (so client knows which currency it is)
    @Override
    public String getCurrency() {
        return targetCurrency;
    }
}
