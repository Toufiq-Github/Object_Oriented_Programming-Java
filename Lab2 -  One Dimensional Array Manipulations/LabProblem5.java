import java.util.*;

public class LabProblem5 {
    public static void main(String[] args) {
        int[] numbers = new int[100];
        Random rand = new Random();

       
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(1000); 
        }

        
        int maxIndex = findMaxIndex(numbers);
        int maxValue = numbers[maxIndex];
        int minIndex = findMinIndex(numbers);
        int minValue = numbers[minIndex];

        
        System.out.println("The highest element is " + maxValue + " at index " + maxIndex);
        System.out.println("The smallest element is " + minValue + " at index " + minIndex);
    }

    
    public static int findMaxIndex(int[] array) {
        int maxIndex = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    
    public static int findMinIndex(int[] array) {
        int minIndex = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[minIndex]) {
                minIndex = i;
            }
        }
        return minIndex;
    }
}
