
import java.util.Scanner;

public class Task3 {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the temperature in degrees Celsius: ");
            double celsius = sc.nextDouble();
            System.out.print("Swith to Kelvin(true) or Fahrenheit(false): ");
            boolean flag = sc.nextBoolean();
            BaseConverted bc = new BaseConverted(celsius);
            System.out.println("Temperature in " + (flag ? "Kelvin": "Fahrenheit") + ": " + bc.convert(flag));
        }
    }
}
