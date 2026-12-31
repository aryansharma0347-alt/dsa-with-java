import java.util.Arrays;

public class cycleSort {
     // This is applicable on for no in range [1 to n]***.
     // The correct index ==>  index = value - 1 ***
     // reason:
     // since there n value and the index start form 0
     // for every el to be at correct index it must be
     // like index = value - 1;
     public static void main(String[] args) {
        int[] arr = {1, 4, 3, 2, 2, 5};
        System.out.println(Arrays.toString(arr));
        Sort(arr);
        System.out.println(Arrays.toString(arr));
     }
     static void Sort(int[] arr){
        int i = 0;
        while (i < arr.length) {
            int correctIndex = arr[i] - 1;
            if(arr[i] > 0 && arr[i] != arr[correctIndex] && arr[i] < arr.length ){
                swap(arr, i, correctIndex);
            }
            else{
                i++;
            }
        }
     }
     static void swap(int[] arr, int first, int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
     }
}
