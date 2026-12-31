import java.util.Arrays;

public class searchin2darray {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        int target = 5;
        System.out.println(normalsearch(arr, target));
       System.out.println(Arrays.toString(BSin2d(arr, target)));
    }
    static int normalsearch(int[][] arr, int target){
        int ans = -1;
        for(int[] row : arr){
            for(int el : row){
                if(el == target){
                    ans = el;
                    break;
                }
            }
        }
        return ans;
    }
    static int[] BSin2d(int[][] arr, int target){
        int row = 0;
        int col = arr[row].length - 1;

        while (row < arr.length && col >= 0) {
             if(arr[row][col] == target){
                    return new int[]{row, col};
                }
                if(arr[row][col] > target){
                    col--;
                }
                else{
                    row++;
                }
        }
        return new int[]{-1, -1};
    }
}
