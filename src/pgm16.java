import java.util.Scanner;

public class pgm16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int a = sc.nextInt();

        System.out.println("Enter second number:");
        int b = sc.nextInt();

        // Make numbers positive
        if (a < 0) a = -a;
        if (b < 0) b = -b;

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }

        System.out.println("GCD (HCF) is: " + a);
    }
}

