
import java.util.Arrays;

public class searchIn2D {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6},
            {9, 10, 11, 12}
        };

        System.out.println(Arrays.toString(search(matrix, 12)));
    }

    static int[] search(int[][] matrix, int target) {
        int start = 0;
        int collen = 0;
        int no_row = 0;
        for(int[] row : matrix){
            collen = Math.max(row.length, collen);
            no_row++;
        }
        int end = no_row * collen - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;

            int row = mid / collen;
            int col = mid % collen;

            if (matrix[row][col] == target) {
                return new int[]{row, col};
            }

            if (matrix[row][col] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return new int[]{-1, -1};
    }
}
