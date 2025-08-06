import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;


public class Main {
    private static final Map<String, Double> exchangeRates = new HashMap<>();

    static{
        exchangeRates.put("EUR", 25.0);
        exchangeRates.put("USD", 23.0);
        exchangeRates.put("GBP", 29.0);
        exchangeRates.put("CZK", 1.0);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to currency changer.");

        System.out.println("Please enter your input currency.");
        System.out.println("EUR/USD/GBP/CZK");
        String from = scanner.nextLine().toUpperCase();

        System.out.println("Please enter your target currency.");
        System.out.println("EUR/USD/GBP/CZK");
        String to = scanner.nextLine().toUpperCase();

        System.out.println("Please enter amount: ");
        double amount = scanner.nextDouble();

        double result = convertCurrency(from, to, amount);

        System.out.printf("%.2f %s = %.2f %s%n", amount, from, result, to);
    }

    public static double convertCurrency(String from, String to, double amount) {
        if (!exchangeRates.containsKey(from) || !exchangeRates.containsKey(to)) {
            System.out.println("Unknown currency.");
            return 0;
        }

        double amountInCZK = amount * exchangeRates.get(from);
        return amountInCZK / exchangeRates.get(to);
    }

}