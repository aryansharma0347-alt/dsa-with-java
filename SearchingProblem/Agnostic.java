public class Agnostic {
    public static void main(String[] args) {
        // int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        // int[] arr = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] arr = {3, 3, 3, 3, 3, 3, 3};
        System.out.println(Agnosticbs(arr, 5));
    }
    static int Agnosticbs(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        if(arr.length == 0){
            return -1;
        }

        if(arr[start] > arr[end]){
            return ABS(arr, target);
        }
        else if(arr[end] > arr[start]){
            return DBS(arr, target);
        }
        else{
            // if (arr[start] == target) {
            //     return start;
            // }
            return LinearSearch(arr, target);
        }


    }
    static int ABS(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if(arr[mid] == target){
                return mid;
            }
            if(arr[mid] > target){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return -1;
    }
    static int DBS(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return mid;
            }
            if(arr[mid] > target){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return -1;
    }
    static int LinearSearch(int[] arr, int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
}
