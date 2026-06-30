import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // System.out.print("Enter a Number");
        // int no2 = sc.nextInt();

        // System.out.print("Enter 2 Number");
        // int no1 = sc.nextInt();
        // if (no2>no1) {
        // System.out.println(no1 + "large");

        // }
        // else{
        // System.out.println(no2 + "large");

        // }

        int age = 19;

        double gpa = 3.4;

        if (age >= 18) {
            if (gpa >= 3.8) {
                System.out.println("Eligable for apply");

            } else if (gpa >= 3.5) {

                System.out.println("Regular ");

            } else {
                System.out.println("Low gpa");
            }

        }

        else {
            System.out.println("Under Age");

        }
     
    }
}