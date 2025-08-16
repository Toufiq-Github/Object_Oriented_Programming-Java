import java.util.Scanner;

public class LabProblems2 {

    public static void main(String[] args) {
        int[] counts = new int[101]; 
        Scanner input = new Scanner(System.in);
        
       
        System.out.println("Enter integers between 1 and 100 (end with 0): ");
        int num = input.nextInt();
        while (num != 0) {
            if (num >= 1 && num <= 100) {
                counts[num]++;
            }
            num = input.nextInt();
        }
        
      
        for (int i = 1; i <= 100; i++) {
            if (counts[i] > 0) {
                System.out.println(i + ": " + counts[i]);
            }
        }
    }
}

