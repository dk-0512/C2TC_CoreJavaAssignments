package activitycode;
import java.util.Scanner;

class C1 {}

class D1 extends C1 {}

public class Code7 {
    public static void main(String[] args) {
        // Option 1: Upcasting (child to parent)
        C1 obj = new D1();   // valid upcasting
        C1 b = (C1) obj;     // redundant cast, but valid
        System.out.println("Casting successful");

        // Scanner example
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();   // use nextInt() for numbers
        System.out.println("You entered: " + n);

        sc.close(); // always close Scanner
    }
}

