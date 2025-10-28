import java.util.Scanner;
public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String ssn = "";
        String mNum = "";
        String menuChoice = "";
        ssn = SafeInput.getRegExString(in, "Enter your SSN (XXX-XX-XXXX)", "^\\d{3}-\\d{2}-\\d{4}$");

        // M number: starts with M or m, followed by 5 digits
        mNum = SafeInput.getRegExString(in, "Enter your student M number (MXXXXX)", "^(M|m)\\d{5}$");

        // Menu choice: one letter, O/S/V/Q (case insensitive)
        menuChoice = SafeInput.getRegExString(in, "Enter your menu choice (O/S/V/Q)", "^[OoSsVvQq]$");

        System.out.println("SSN: " + ssn);
        System.out.println("M Number: " + mNum);
        System.out.println("Menu Choice: " + menuChoice);
    }



}
