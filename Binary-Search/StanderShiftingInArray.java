import java.util.Arrays;

// 1, 2, 3, 4, 5;
// 5, 4, 1, 2, 3;
// This SHifthin Method are not optimal it's pure brute force. ^-^

public class StanderShiftingInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        System.out.println(Arrays.toString(arr));
        KLeftShift(arr, k);
        System.out.println(Arrays.toString(arr));
    }
    static void SingleRightShift(int[] arr){
        int ans = arr[arr.length - 1];
        for(int i = arr.length - 1; i > 0; i--){
            arr[i] = arr[i - 1];
        }
        arr[0] = ans;
    }
    static void KRightShift(int[] arr, int k){
        k = k % arr.length;

        for(int i = 0; i < k; i++){
            SingleRightShift(arr);
        }
    }
    static void LeftSingleShift(int[] arr){
        int ans = arr[0];
        for(int i = 0; i < arr.length - 1; i++){
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = ans;
    }
    static void KLeftShift(int[] arr, int k){
        k %= arr.length;

        for(int i = 0; i < k; i++){
            LeftSingleShift(arr);
        }
    }
}
