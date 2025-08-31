import java.util.Scanner;

public class Product {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double Number1;
        double Number2;
        double result;
        System.out.print("Enter the first number: ");
        Number1 = scanner.nextDouble();
        System.out.print("Enter the second number: ");
        Number2 = scanner.nextDouble();
        result = Number1 * Number2;
        System.out.print("The product is " + result);
    }
}
