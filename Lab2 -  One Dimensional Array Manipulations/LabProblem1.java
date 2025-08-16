import java.util.Scanner;

public class LabProblem1 {
   public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      int numStudents;
      int[] scores;

      System.out.print("Enter the number of students: ");
      numStudents = input.nextInt();

      scores = new int[numStudents];

      // Get the scores from the user
      for (int i = 0; i < numStudents; i++) {
         System.out.print("Enter the score for student " + (i+1) + ": ");
         scores[i] = input.nextInt();
      }

      // Find the highest score
      int highestScore = scores[0];
      for (int i = 1; i < numStudents; i++) {
         if (scores[i] > highestScore) {
            highestScore = scores[i];
         }
      }

      // Assign grades based on the scheme
      char[] grades = new char[numStudents];
      for (int i = 0; i < numStudents; i++) {
         int score = scores[i];
         if (score >= highestScore - 10) {
            grades[i] = 'A';
         } else if (score >= highestScore - 20) {
            grades[i] = 'B';
         } else if (score >= highestScore - 30) {
            grades[i] = 'C';
         } else if (score >= highestScore - 40) {
            grades[i] = 'D';
         } else {
            grades[i] = 'F';
         }
      }

      // Print out the results
      System.out.println("\nGrades:");
      for (int i = 0; i < numStudents; i++) {
         System.out.println("Student " + (i+1) + " score is " + scores[i] +
                            " and grade is " + grades[i]);
      }
   }
}
