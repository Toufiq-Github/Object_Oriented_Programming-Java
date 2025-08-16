import java.util.Arrays;
import java.util.Comparator;

public class Sort2DArrayByColumn {
    public static void main(String[] args) {
        int[][] arr = {
            {39, 27, 11, 42},
            {10, 93, 91, 90},
            {54, 78, 56, 89},
            {24, 64, 20, 65}
        };
        int colToSort = 2; 
        Arrays.sort(arr, Comparator.comparingInt(a -> a[colToSort]));
        for (int[] row : arr) {
            System.out.println(Arrays.toString(row));
        }
    }
}
