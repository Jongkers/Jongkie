import java.util.Scanner;

public class Technical2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========== SURVEY FORM ==========");
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter your Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter your School/University: ");
        String school = sc.nextLine();

        System.out.println("\n==============================");
        System.out.println("        SURVEY SUMMARY       ");
        System.out.println("==============================");
        System.out.println("Name          : " + name);
        System.out.println("Age           : " + age);
        System.out.println("School        : " + school);
        System.out.println("================================");
        System.out.println("Thank you for answering!");
        
        sc.close();
    }
}