/**
 * ConverterEngine.java
 * Utility class for converting various world currencies to INR.
 * Demonstrates OOP concept: STATIC MEMBERS (variables + methods).
 * No object of this class needs to be created — all access is via class name.
 */
public class ConverterEngine {

    // ---------- STATIC FINAL EXCHANGE RATE CONSTANTS (1 unit -> INR) ----------
    public static final double USD_TO_INR = 83.0;
    public static final double EUR_TO_INR = 90.0;
    public static final double GBP_TO_INR = 105.0;
    public static final double JPY_TO_INR = 0.56;
    public static final double AUD_TO_INR = 55.0;

    // Private constructor prevents object creation (pure utility class)
    private ConverterEngine() {
    }

    /**
     * Converts the given amount of the specified currency into INR.
     *
     * @param amount       amount to convert
     * @param currencyType currency code (USD, EUR, GBP, JPY, AUD)
     * @return converted amount in INR, or -1 if currency type is invalid
     */
    public static double convert(double amount, String currencyType) {
        if (amount < 0) {
            System.out.println("Error: Amount cannot be negative.");
            return -1;
        }

        switch (currencyType.toUpperCase()) {
            case "USD":
                return amount * USD_TO_INR;
            case "EUR":
                return amount * EUR_TO_INR;
            case "GBP":
                return amount * GBP_TO_INR;
            case "JPY":
                return amount * JPY_TO_INR;
            case "AUD":
                return amount * AUD_TO_INR;
            default:
                System.out.println("Error: Invalid currency type \"" + currencyType + "\".");
                return -1;
        }
    }

    /**
     * Returns the exchange rate (1 unit -> INR) for a given currency code.
     * Useful for displaying rates to the user.
     */
    public static double getRate(String currencyType) {
        switch (currencyType.toUpperCase()) {
            case "USD": return USD_TO_INR;
            case "EUR": return EUR_TO_INR;
            case "GBP": return GBP_TO_INR;
            case "JPY": return JPY_TO_INR;
            case "AUD": return AUD_TO_INR;
            default: return -1;
        }
    }

    /**
     * Displays all supported currencies and their current rates.
     */
    public static void displaySupportedCurrencies() {
        System.out.println("\nSupported Currencies (1 unit -> INR):");
        System.out.println("  USD -> " + USD_TO_INR);
        System.out.println("  EUR -> " + EUR_TO_INR);
        System.out.println("  GBP -> " + GBP_TO_INR);
        System.out.println("  JPY -> " + JPY_TO_INR);
        System.out.println("  AUD -> " + AUD_TO_INR);
    }
}
