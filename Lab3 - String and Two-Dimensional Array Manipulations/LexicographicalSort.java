import java.util.Arrays;
import java.util.Scanner;

public class LexicographicalSort {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of words: ");
        int n = input.nextInt();
        input.nextLine();
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter word " + (i+1) + ": ");
            words[i] = input.nextLine();
        }
        Arrays.sort(words);
        System.out.println("In lexicographical order:");
        for (String word : words) {
            System.out.println(word);
        }
    }
}
