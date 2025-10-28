import java.util.Scanner;
public class FavNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        int favInt = 0;
        double favDouble = 0.0;
        favInt = SafeInput.getInt(scanner, "Enter your favorite integer");
        favDouble = SafeInput.getDouble(scanner, "Enter your favorite double");
        System.out.println("Your favorite integer is: " + favInt);
        System.out.println("Your favorite double is: " + favDouble);
    }
}
