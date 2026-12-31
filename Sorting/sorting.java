import java.util.Arrays;

public class sorting {
    public static void main(String[] args) {
        int[] arr = {3, 1, 5, 4, 2};
        System.out.println(Arrays.toString(arr));
        // bubbleSort(arr);
        // selectionSort(arr);
        insertionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void bubbleSort(int[] arr){
        int len = arr.length;
        for(int i = 0; i < len - 1; i++){
            boolean swaped = false;
            for(int j = 0; j < len - 1 - i; j++){
                if(arr[j] > arr[j + 1]){
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaped = true;
                }
            }
            if(!swaped){
                break;
            }
        }
    }
    static void selectionSort(int[] arr){
        int len = arr.length;
        for(int i = 0; i < len - 1; i++){
            int min = minIndex(arr, i + 1);
            if(arr[i] > arr[min]){
                int temp = arr[i];
                arr[i] = arr[min];
                arr[min] = temp;
            }
        }
    }
    static int minIndex(int[] arr, int start){
        int len = arr.length;
        int min = start;
        for(int i = start + 1; i < len; i++){
            if(arr[i] < arr[min]){
                min = i;
            }
        }
        return min;
    }
    static void insertionSort(int[] arr){
        int len = arr.length;
        for(int i = 0; i < len; i++){
            int j = i;
            while (j > 0 && arr[j - 1] > arr[j]) {
                int temp = arr[j - 1];
                arr[j - 1] = arr[j];
                arr[j] = temp;
                j--;
            }
        }
    }
}
