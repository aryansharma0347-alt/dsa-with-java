public class p268 {
    class Solution {
        public static void main(String[] args) {
            int[] nums = { 3, 0, 1 };
            System.out.println(missingNumber(nums));
        }

        public static int missingNumber(int[] nums) {
            int i = 0;
            while (i < nums.length) {
                int correctIndex = nums[i];
                if (nums[i] < nums.length && nums[i] != nums[correctIndex] ) {
                    // why this nums[i] < nums.length ?
                    // The el start form 0 to n. Therefore the Index = value.
                    // [3, 0, 1] the range will be [0, 3] = 4 el.
                    // range = nums.length. ==> 4.
                    //  0  1  2 ==> Index.
                    // [3, 0, 1] in this case the 3 should be at the index 3
                    // which is not possible. Therefore the nums[i] < nums.length
                    // if nums[i] > nums.length then run else bolck (i++)
                    // final ans:
                    //  0  1  2
                    // [0, 1, 3]
                    swap(nums, i, correctIndex);
                } else {
                    i++;
                }
            }
            // Do linear traversel and check wether the nums[i] != i
            // In that case the missing el will be the index.
            // [3, 0, 1] ==> After the cycleSort(nums) ==> [0, 1, (3)]
            for (int j = 0; j < nums.length; j++) {      // 0  1  (2) ==> Index.
                if (nums[j] != j) {
                    // at this palce of index the value is the missing
                    return j;
                }
            }

            return nums.length;
        }

        static void swap(int[] arr, int first, int second) {
            int temp = arr[first];
            arr[first] = arr[second];
            arr[second] = temp;
        }
    }
}
