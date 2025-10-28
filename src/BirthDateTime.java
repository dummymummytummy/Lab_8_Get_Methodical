import java.sql.SQLOutput;
import java.util.Scanner;
public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int birthYear = 0;
        int birthMonth = 0;
        int birthDay = 0;
        int hours=0;
        int minutes=0;

        birthYear = SafeInput.getRangedInt(in, "Enter your birth year: ", 1949, 2016);
        birthMonth = SafeInput.getRangedInt(in, "Enter your birth month (1-12): ",0,13 );


        switch (birthMonth) {
            case 2:
                birthDay = SafeInput.getRangedInt(in, "Enter your birth day (1–29)", 0, 30);
                break;
            case 4: case 6: case 9: case 11:
                birthDay = SafeInput.getRangedInt(in, "Enter your birth day (1–30)", 0, 31);
                break;
            default:
                birthDay = SafeInput.getRangedInt(in, "Enter your birth day (1–31)", 0, 32);
                break;
        }

        hours = SafeInput.getRangedInt(in, "Enter the hour you were born (0-23): ",0,24 );
        minutes = SafeInput.getRangedInt(in, "Enter the minutes you were born (0-59): ",0,60 );
        System.out.println("Birth Year: " + birthYear);
        System.out.println("Birth Month: " + birthMonth);
        System.out.println("Hour of Birth: " + hours );
        System.out.println("Minutes of Birth: " + minutes );




        }
    }

