public class BS {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 9, 11, 12, 14, 20, 36, 48};

        System.out.println(BinarySearch(arr, 12));
        System.out.println(Binary(arr, 12));
    }
    static boolean BinarySearch(int[] arr, int target){
        if(arr.length == 0){
            return false;
        }
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if(arr[mid] == target){
                return true;
            }
            if(arr[mid] > target){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return false;
    }
    static int Binary(int[] arr, int target){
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
}
