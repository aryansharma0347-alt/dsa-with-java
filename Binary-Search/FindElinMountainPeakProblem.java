public class FindElinMountainPeakProblem {
    public static void main(String[] args) {
        int[] arr = {1, 2, 6, 7, 8, 9, 10, 12, 11, 5, 4, 3};
        int target = 1;
        int ans = -1;

        int peak = Peak(arr);

        ans = LeftBinarySearch(arr, target, 0, peak, true);

        if(ans == -1){
            ans = LeftBinarySearch(arr, target, peak + 1, arr.length - 1, false);
        }

        System.out.println(ans);
    }
    static int Peak(int[] nums){
       int start = 0;
        int end = nums.length - 1;

        while (start != end) {

            int mid = start + (end - start) / 2;
            if(nums[mid] > nums[mid + 1]){
                end = mid;
            }
            else{
                start = mid + 1;
            }
        }
        return start;
    }
    static int LeftBinarySearch(int[] arr, int target, int start, int end, boolean state){

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return mid;
            }

            if(state){
                if(arr[mid] > target){
                    end = mid - 1;
                }
                else{
                    start = mid + 1;
                }
            }
            else{
                if(arr[mid] > target){
                    start = mid + 1;
                }
                else{
                    end = mid - 1;
                }
            }

        }
        return -1;
    }
}
