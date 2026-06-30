import java.util.Scanner;

public class datatype {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Your Age");
        int Age = sc.nextInt();
        System.out.println("OLD BaG " + Age);

        System.out.println("Number");
        int num = sc.nextInt();
        System.out.println("ODD Naki EVEN");

            System.out.println("What");
        int kon = sc.nextInt();
        System.out.println("Type");


         if (kon  < 0 ) {
            System.out.println("Negative");

        } else if (kon > 0) {
            System.out.println("Positive ");

        } else {
            System.out.println("Zero");





        if (num % 2 == 0) {
            System.out.println("Even");

        } else {
            System.out.println("Odd ");
        }

        if (Age >= 50) {
            System.out.println("Older");

        } else if (Age >= 18) {
            System.out.println("Adult ");

        } else {
            System.out.println("Minor");



            // byte bytevalue = 100;// Byte
            // short shortvalue = 2000;// Short
            // int intvalue = 500000000;// Integer
            // long longvalue = 100000000000L;// Long
            // float floatvalue = 10.5f;// Float
            // double doublevalue = 99.99;// Double
            // char charvalue = 'l';// Charactor
            // boolean bvalue = true;// Boolean

            // // non primitive data types
            // int[] arryvalue = { 10, 20, 30, 40, 500 };
            // String Stringvalue = "Java ";
            // Object objectvalue = " This is an object ";
            // float[] floatarryvalue = { 1.1f, 2.2f, 3.3f };

        }

    }
    }}
