import java.util.Arrays;

public class p645 {
   // https://leetcode.com/problems/set-mismatch/description/
    public static void main(String[] args) {
        int[] nums = {1,1};
        System.out.println(Arrays.toString(findErrorNums(nums)));
    }
    public static int[] findErrorNums(int[] nums) {
        int i = 0;
        int n = nums.length;

        while (i < n) {
            int checkIndex = nums[i] - 1;
            if(nums[i] != nums[checkIndex]){
                swap(nums, i, checkIndex);
            }
            else{
                i++;
            }
        }

        //  0 1 2 1
        // [1,2,2,4]

        for(int index = 0; index < n; index++){
            if(nums[index] != index + 1){
                return new int[]{nums[index], index + 1};
            }
        }
        return new int[]{-1, -1};
    }
    static void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}
