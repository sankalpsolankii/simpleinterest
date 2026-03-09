import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;

public class InterestCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Using Locale.US to ensure currency is formatted as $
        NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(Locale.US);

        System.out.println("=== Professional Simple Interest Calculator ===");

        // 1. Get Principal
        double principal = getValidDouble(scanner, "Enter the principal amount (e.g., 1000): ");

        // 2. Get Interest Rate
        double annualRate = getValidDouble(scanner, "Enter the annual interest rate in % (e.g., 5.5): ");

        // 3. Get Time
        double years = getValidDouble(scanner, "Enter the time period in years: ");

        // Calculations
        // Interest = (P * R * T) / 100
        double interestEarned = (principal * annualRate * years) / 100;
        double totalBalance = principal + interestEarned;

        // Display Results
        System.out.println("\n--- Investment Summary ---");
        System.out.printf("Initial Principal:  %s%n", currencyFormatter.format(principal));
        System.out.printf("Interest Rate:      %.2f%%%n", annualRate);
        System.out.printf("Duration:           %.1f years%n", years);
        System.out.println("---------------------------");
        System.out.printf("Interest Earned:    %s%n", currencyFormatter.format(interestEarned));
        System.out.printf("Total Balance:      %s%n", currencyFormatter.format(totalBalance));
        
        scanner.close();
    }

    /**
     * Helper method to ensure the user enters a valid positive number.
     */
    private static double getValidDouble(Scanner sc, String prompt) {
        double value = -1;
        while (value < 0) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                value = sc.nextDouble();
                if (value < 0) System.out.println("❌ Value cannot be negative.");
            } else {
                System.out.println("❌ Invalid input. Please enter a number.");
                sc.next(); // clear buffer
            }
        }
        return value;
    }
}
