
import java.util.Scanner;

public class Task4 {
    public static double angle(int hours, int minutes) {
        hours = hours % 12;

        int minute_angle = minutes * 6;
        double hour_angle = hours * 30.0 + minutes * 0.5;

        double angle = Math.abs(hour_angle - minute_angle);

        return Math.min(angle, 360 - angle);
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter hours and minutes: ");
            System.out.println(angle(sc.nextInt(), sc.nextInt()));
        } 
    }
}
