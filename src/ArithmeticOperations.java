import java.util.Scanner;

public class ArithmeticOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        System.out.print("Enter first integer: ");
        int A = sc.nextInt();

        System.out.print("Enter second integer: ");
        int B = sc.nextInt();


        System.out.println("Addition = " + (A + B));
        System.out.println("Subtraction = " + (A - B));
        System.out.println("Multiplication = " + (A * B));
        System.out.println("Division = " + (A / B));
        System.out.println("Modulus = " + (A % B));

        sc.close();
    }
}