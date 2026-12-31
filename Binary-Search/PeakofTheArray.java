public class PeakofTheArray {
    public static void main(String[] args) {
       int[] arr = {1, 2, 3, 4, 5, 6, 2, 1, 0};
        System.out.println(PeakOfMountain(arr));

    }
    static int PeakOfMountain(int[] nums){
        int start = 0;
        int end = nums.length - 1;

        while (start != end) {

            int mid = start + (end - start) / 2;
            if(nums[mid] > nums[mid + 1]){
                end = mid;
            }
            if(nums[mid] < nums[mid + 1]){
                start = mid + 1;
            }
        }
        return start;
    }
}
