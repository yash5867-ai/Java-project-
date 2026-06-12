import java.util.Scanner;

/**
 * Main.java
 * Entry point - demonstrates calling static methods of ConverterEngine
 * WITHOUT creating any object of that class.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice;

        System.out.println("===== Global Currency Converter =====");
        ConverterEngine.displaySupportedCurrencies();

        do {
            System.out.print("\nEnter Amount: ");
            double amount = sc.nextDouble();

            System.out.print("Enter Currency (USD/EUR/GBP/JPY/AUD): ");
            String currency = sc.next();

            // Calling static method directly using class name - no object created
            double result = ConverterEngine.convert(amount, currency);

            if (result != -1) {
                System.out.printf("Converted Amount in INR: %.2f%n", result);
            }

            System.out.print("\nDo you want to convert another amount? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        System.out.println("\nThank you for using Global Currency Converter!");
        sc.close();
    }
}