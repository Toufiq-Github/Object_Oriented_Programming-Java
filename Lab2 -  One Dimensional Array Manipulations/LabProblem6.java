import java.util.*;

public class LabProblem6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the number of students: ");
        int numStudents = input.nextInt();

        
        String[] names = new String[numStudents];
        int[] scores = new int[numStudents];

        
        for (int i = 0; i < numStudents; i++) {
            System.out.print("Enter the name of student " + (i+1) + ": ");
            names[i] = input.next();
            System.out.print("Enter the score of student " + (i+1) + ": ");
            scores[i] = input.nextInt();
        }

        
        Arrays.sort(scores);
        int[] reversedScores = new int[numStudents];
        for (int i = 0; i < numStudents; i++) {
            reversedScores[i] = scores[numStudents - 1 - i];
        }

        
        System.out.println("Student names in decreasing order of their scores:");
        for (int i = 0; i < numStudents; i++) {
            int index = Arrays.binarySearch(reversedScores, scores[i]);
            if (index >= 0) {
                System.out.println(names[numStudents - 1 - index]);
            }
        }
    }
}
