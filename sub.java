// public class sub {
//     public static void main(String[] args) {
//         int a = 105;
//         int b = 45;

//         int subtraction = a - b;

//         System.out.println("Subtraction of " +  a + " and " + b + " is: " + subtraction);
//     }
    
// }

import java.util.Scanner;

public class sub {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int a = scanner.nextInt();

        System.out.print("Enter the second number: ");
        int b = scanner.nextInt();

        int subtraction = a - b;

        System.out.println("Subtraction of " + a + " and " + b + " is: " + subtraction);
        scanner.close();
    }  
}
