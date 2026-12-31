
public class SearchIn2DbyBinarysearch {
    public static void main(String[] args) {
        int[][] arr = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {28, 29, 37, 49},
            {33, 34, 38, 50}
        };
        System.out.println((searchMatrix(arr, 15)));
    }
    // search in the row provided for the given range of col.
    static boolean binarySerach(int[][] arr, int target, int row, int scol, int ecol){
        while (scol <= ecol) {
            int mid = scol + (ecol - scol) / 2;
            if(arr[row][mid] == target){
                return true;
            }
            if(arr[row][mid] > target){
              ecol = mid - 1;
            }
            else{
                scol = mid + 1;
            }
        }
        return false;
    }
    static boolean searchMatrix(int[][] matrix, int target){
        int rows = matrix.length;
        int cols = matrix[0].length;
        if(cols == 0){
            return false;
        }
        if(rows == 1){
            return binarySerach(matrix, target, 0, 0, cols - 1);
        }

        // run the loop till there are only two rows present.

        int startrow = 0;
        int endrow = rows - 1;
        int midcol = cols / 2;

        while (startrow < (endrow - 1)) {
            int midrow = startrow + (endrow - startrow) / 2;
            if(matrix[midrow][midcol] == target){
                return true;
            }
            if(matrix[midrow][midcol] < target){
                startrow = midrow;
            }
            else{
                endrow = midrow;
            }
        }

        if(matrix[startrow][midcol] == target){
            return true;
        }
        if(matrix[startrow + 1][midcol] == target){
            return true;
        }

        // serach in 1st half.
        if(target < matrix[startrow][midcol]){
            return binarySerach(matrix, target, startrow, 0, midcol - 1);
        }
        // serach in 2nd half.
        if(target > matrix[startrow][midcol] && target <= matrix[startrow][cols - 1]){
            return binarySerach(matrix, target, startrow, midcol + 1, cols - 1);
        }
        // serach in 3rd half.
        if(target < matrix[startrow + 1][midcol]){
            return binarySerach(matrix, target, startrow + 1, 0,  midcol - 1);
        }
        // serach in 4th half.
        else{
            return binarySerach(matrix, target, startrow + 1, midcol + 1, cols - 1);
        }
    }
}
