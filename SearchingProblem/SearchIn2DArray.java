import java.util.Arrays;

public class SearchIn2DArray {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3},
            {4, 5},
            {6, 7, 8, 9}
        };
        int target = 3;

        int[] ans = searchs(arr, target); // formart will be like this {row, col}
        System.out.println(search(arr, target));
        System.out.println(Arrays.toString(ans));
        System.out.println(max(arr));

    }
    static boolean search(int[][] arr, int target){
       for(int row = 0; row < arr.length; row++){
        for(int col = 0; col < arr[row].length; col++){
            if(arr[row][col] == target){
                return true;
            }
        }
       }
        return false;
    }
    static int[] searchs(int[][] arr, int target){
        for(int row = 0; row < arr.length; row++){
            for(int col = 0; col < arr[row].length; col++){
                if(arr[row][col] == target){
                    return new int[] {row, col};
                }
            }
        }
        return new int[] {-1, -1};
    }
    static int max(int[][] arr){
        // int max = arr[0][0];
        // for(int row = 1; row < arr.length; row++){
        //     for(int col = 1; col < arr[row].length; col++){
        //         if(arr[row][col] > max){
        //             max = arr[row][col];
        //         }
        //     }
        // }
        // return max;

        int max = Integer.MIN_VALUE;
       for(int[] ints : arr){
        for(int el : ints){
            if(el > max){
                max = el;
            }
        }
       }
       return max;
    }
}
