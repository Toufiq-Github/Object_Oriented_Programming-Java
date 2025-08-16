import java.util.Random;

public class MatrixFinder {
    public static void main(String[] args) {
        int[][] matrix = new int[4][4];
        Random rand = new Random();
        int maxRowIndex = 0;
        int maxRowOnesCount = 0;
        int maxColIndex = 0;
        int maxColOnesCount = 0;

        
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = rand.nextInt(2);
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }

       
        for (int i = 0; i < matrix.length; i++) {
            int onesCountInRow = 0;
            int onesCountInCol = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                onesCountInRow += matrix[i][j];
                onesCountInCol += matrix[j][i];
            }
            if (onesCountInRow > maxRowOnesCount) {
                maxRowOnesCount = onesCountInRow;
                maxRowIndex = i;
            }
            if (onesCountInCol > maxColOnesCount) {
                maxColOnesCount = onesCountInCol;
                maxColIndex = i;
            }
        }

        
        System.out.println("The largest row index " + maxRowIndex);
        System.out.println("The largest column index " + maxColIndex);
    }
}

