
import java.util.Scanner;

public class MinutesToYearsDays {

    public static void main(String[] args) {
 

    Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of minutes: ");
        long minutes = input.nextLong();

        // Calculate the number of minutes in a day and a year
        final int MINUTES_PER_DAY = 60 * 24;
        final int MINUTES_PER_YEAR = MINUTES_PER_DAY * 365;

        // Calculate the number of years and days from the input minutes
        long years = minutes / MINUTES_PER_YEAR;
        long days = (minutes % MINUTES_PER_YEAR) / MINUTES_PER_DAY;

        System.out.println(minutes + " minutes is approximately " + years + " years and " + days + " days.");
    }
}
