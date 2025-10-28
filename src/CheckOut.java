import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double itemPrice= 0;
        double total = 0.0;
        boolean YNConfirm = false;

        System.out.println("Welcome to the $10 Store!");
        System.out.println("Enter the price of each item (between $0.50 and $10.00).");

        do {

            itemPrice = SafeInput.getRangedDouble(in, "Enter item price", 0.49, 10.01);
            total += itemPrice;


            YNConfirm = SafeInput.getYNConfirm(in, "Do you have more items (Y/N)?");

        } while (YNConfirm);


        System.out.printf("\nTotal cost of your items: $%.2f%n", total);
    }
}
