public class Infinitarray {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170};
        int target = 10;
        System.out.println(ans(arr, target));
    }
    static int BinarySearch(int[] arr, int target, int start, int end){

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return mid;
            }
            if(target > arr[mid]){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }
    static int ans(int[] arr, int target){
        int start = 0;
        int end = 1;

        while (target > arr[end]) {
            int newstart = end + 1; // sice i have to use start in the end so we are using newstart.
            end = end + ((end - start + 1) * 2);
            start = newstart;
        }
        return BinarySearch(arr, target, start, end);
    }
}
