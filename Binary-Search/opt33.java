public class opt33 {
    public static void main(String[] args) {
        int[] arr = {2, 1, 3};
        int target = 3;
        System.out.println(search(arr, target));
    }
    static int search(int[] nums, int target){
         int start = 0;
        int end = nums.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if(nums[mid] == target){
                return mid;
            }
            if(nums[mid] > nums[end]){
                start = mid + 1;
            }
            else{
                end = mid;
            }
        }
       return start;
    }
}
