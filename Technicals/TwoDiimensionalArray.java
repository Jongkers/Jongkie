package Technicals;

public class TwoDiimensionalArray {
    public static void main(String[] args) {
        
        Object[][] studentarr = {
            {"peter", 75, 77},
            {"clark", 78, 80},
            {"logan", 82, 84}
        };

        System.out.println("Students Grades and Average: \n");

        for (int i = 0; i < studentarr.length; i++) {
            String name = (String) studentarr[i][0];
            int grade1 = (int) studentarr[i][1];
            int grade2 = (int) studentarr[i][2];


            double average = (grade1 + grade2) / 2.0;

            System.out.println("Name: " + name);
            System.out.println("Grades: " + grade1 + ", " + grade2);
            System.out.println("Average: " + average);
            System.out.println("----------------------");
        }

    }
}
