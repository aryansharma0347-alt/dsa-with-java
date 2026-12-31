import java.util.ArrayList;
import java.util.List;

public class p448 {
    public static void main(String[] args) {
        int[] nums = { 4, 3, 2, 7, 8, 2, 3, 1 };
        //  0  1  2  3  4  5  6  7 ==> Index.
        // [1, 2, 3, 4, 3, 2, 7, 8]
        System.out.println(findDisappearedNumbers(nums));
    }

    static List<Integer> findDisappearedNumbers(int[] nums) {
        int i = 0;
        int n = nums.length;

        while (i < n) {
            int correctIndex = nums[i] - 1;
            if (nums[i] > 0 && nums[i] <= n && nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

       List<Integer> missingValue = new ArrayList<>();
       for(int index = 0; index < n; index++){
        if(nums[index] != index + 1){
            missingValue.add(index + 1);
        }
       }
       System.out.println(missingValue.size());
       return missingValue;
    }

    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
}
