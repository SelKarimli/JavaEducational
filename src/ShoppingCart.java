import java.util.Scanner;
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String item = scanner.nextLine();
        double price = scanner.nextDouble();
        int quantity = scanner.nextInt();
        char currency = '$';
        double total = price * quantity;
        scanner.close();
    }
}