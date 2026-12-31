import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class p442 {
    //https://leetcode.com/problems/find-all-duplicates-in-an-array/description/
    public static void main(String[] args) {
        int[] nums = {4,3,2,7,8,2,3,1};
        //  0  1  2  3  4  5  6  7
        // [4, 3, 2, 7, 8, 2, 3, 1]
        // [1, 2, 3, 4, 3, 2, 7, 8]
        System.out.println(Arrays.toString(nums));
        findDuplicates(nums);
        System.out.println(Arrays.toString(nums));
        System.out.println(findDuplicates(nums));

    }
    public static List<Integer> findDuplicates(int[] nums) {
        int i = 0;
        int n = nums.length;

        while (i < n) {
            int correctIndex = nums[i] - 1;
            if(nums[i] > 0 && nums[i] != nums[correctIndex]){
                swap(nums, i, correctIndex);
            }
            else{
                i++;
            }
        }
        List<Integer> allDuplicates = new ArrayList<>();
        for(int index = 0; index < n; index++){
            if(nums[index] != index + 1){
                allDuplicates.add(nums[index]);
            }
        }
        // allDuplicates.sort(null);
        return allDuplicates;
    }
    static void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}
