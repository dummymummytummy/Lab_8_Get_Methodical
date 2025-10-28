public class CtoFTableDisplay {

    public static void main(String[] args) {
        System.out.println("Celsius    Fahrenheit");
        System.out.println("--------------------");

        // Loop from -100 to 100
        for (int c = -100; c <= 100; c++) {
            double f = CtoF(c);
            System.out.printf("%7d  %10.2f\n", c, f);
        }
    }

    public static double CtoF(double Celsius) {
        return (Celsius * 9 / 5) + 32;
    }
}
