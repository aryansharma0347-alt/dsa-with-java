import java.util.Arrays;

public class understandingofcyclesort {
    public static void main(String[] args) {
        int[] nums = {3, 2, 4, 5 , 1};
        System.out.println(Arrays.toString(nums));
        System.out.println(firstMissingPositive(nums));
        System.out.println(Arrays.toString(nums));
    }
    static void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
    static int firstMissingPositive(int[] nums){
        int i = 0;
        while (i < nums.length){
            if(nums[i] > 0 && nums[i] <= nums.length && nums[i] != nums[nums[i] - 1]){
                swap(nums, i, nums[i] - 1);
            }
            else{
                i++;
            }
        }
        for(int index = 0; index < nums.length; index++){
            if(nums[index] != index + 1){
                return index + 1;
            }
        }
        return nums.length + 1;
    }
}
