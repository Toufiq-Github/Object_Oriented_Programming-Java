import java.util.*;

public class LabProblem4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[10];
        int count = 0;

        System.out.print("Enter ten numbers: ");
        for (int i = 0; i < numbers.length; i++) {
            int number = input.nextInt();
            if (isDistinct(numbers, number)) {
                numbers[count] = number;
                count++;
            }
        }

        System.out.println("The number of distinct numbers is " + count);
        System.out.print("The distinct numbers are:");
        for (int i = 0; i < count; i++) {
            System.out.print(" " + numbers[i]);
        }
    }

    public static boolean isDistinct(int[] array, int number) {
        for (int i = 0; i < array.length; i++) {
            if (number == array[i]) {
                return false;
            }
        }
        return true;
    }
}

