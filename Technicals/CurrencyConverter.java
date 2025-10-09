package Technicals;
import java.util.Scanner;

public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount in Php: ");
        double php = sc.nextDouble();

        double phpPerUsd = 43.33089;
        double euroPerUsd = 0.734719;
        double yuanPerUsd = 6.346934;
        double korunaPerUsd = 18.77263;
        double kronePerUsd = 5.449007;
        double sheqelPerUsd = 3.726334;
        double dinarPerUsd = 0.274588;

        double usd = php / phpPerUsd;
        double euro   = usd * euroPerUsd;
        double yuan   = usd * yuanPerUsd;
        double koruna = usd * korunaPerUsd;
        double krone  = usd * kronePerUsd;
        double sheqel = usd * sheqelPerUsd;
        double dinar  = usd * dinarPerUsd;

        System.out.println("\nThe amount's equivalent to:");
        System.out.printf("US Dollar is \t: \t%.6f%n", usd);
        System.out.printf("Euro \t\t: \t%.6f%n", euro);
        System.out.printf("Yuan \t\t: \t%.6f%n", yuan);
        System.out.printf("Koruna \t\t: \t%.6f%n", koruna);
        System.out.printf("Krone \t\t: \t%.6f%n", krone);
        System.out.printf("Sheqel \t\t: \t%.6f%n", sheqel);
        System.out.printf("Dinar \t\t: \t%.6f%n", dinar);

        sc.close();
    }
}