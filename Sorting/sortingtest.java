import java.util.Arrays;

public class sortingtest {
    public static void main(String[] args) {
        int[] nums = {5, 9, 6, 2, 1, 3, 4, 8, 7};
        insertionsort(nums);
        System.out.println(Arrays.toString(nums));
    }
    static void insertionsort(int[] nums){
        for(int i = 1; i < nums.length; i++){
            int j = i;
            while (j > 0 && nums[j - 1] >  nums[j]) {
                int temp = nums[j - 1];
                nums[j - 1] = nums[j];
                nums[j] = temp;
                j--;
            }
        }
    }
}
