package Technicals;
import java.util.Scanner;

public class InterestCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;

        do {
            System.out.print("Enter initial bank account balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter annual interest rate: ");
            double annualRate = sc.nextDouble();

            double rate = annualRate / 100.0;

            int years = 10;

            double annualBalance = balance;
            for (int i = 1; i <= years; i++) {
                annualBalance += annualBalance * rate;
            }

            double monthlyBalance = balance;
            double monthlyRate = rate/ 12.0;
            for (int i = 0; i < years * 12; i++) {
                monthlyBalance += monthlyBalance * monthlyRate;
            }

            double dailyBalance = balance;
            double dailyRate = rate / 365.0;
            for (int i = 0 ; i < years * 365; i++) {
                dailyBalance += dailyBalance * dailyRate;
            }

            System.out.println("\nAfter " + years + " years:");
            System.out.printf("Compounded Annually: %.2f%n", annualBalance);
            System.out.printf("Compounded Monthly : %.2f%n", monthlyBalance);
            System.out.printf("Compounded Daily   : %.2f%n", dailyBalance);

            
            System.out.print("\nDo you want to calculate again? (yes/no): ");
            choice = sc.next();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Program ended. Goodbye!");
        sc.close();
    }       
}
