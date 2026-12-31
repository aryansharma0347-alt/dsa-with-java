

public class p287 {
    // https://leetcode.com/problems/find-the-duplicate-number/
    public static void main(String[] args) {
        int[] nums = {1,3,4,2,2};
       System.out.println(findDuplicate(nums));
    }
    public static int findDuplicate(int[] nums) {
        int i = 0;
        int n = nums.length;
        // Since the nums contain from [1, n]; ==> arr[i] > 0***.
        // Therefor the index = value - 1;
        //  0  1  2  3  4
        // [1, 3, 4, 2, 2]
        // after some passes
        // [1, 2, 3, 4, 2]
        //              i
        // AT THIS POINT:
        // Index = 4;
        // Value = 2;
        // CorrectIndex for i will be = value - 1. ==> 2 - 1 = 1;
        // So in this case it will swap(arr, 4, 1).
        // but wait the value at the indexs (1, 4) are same which result no swap. i++
        // In the end we will get the value that is duplicated at the end.

        while (i < n) {
            int correctIndex = nums[i] - 1;
            if(nums[i] > 0 && nums[i] != nums[correctIndex]){
                swap(nums, i, correctIndex);
            }
            else{
                i++;
            }
        }

        return nums[nums.length - 1];

    }
    static void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}
