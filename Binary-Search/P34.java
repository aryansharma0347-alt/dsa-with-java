import java.util.Arrays;

public class P34{
    public static void main(String[] args) {
        int[] nums = {2, 2};
        int target = 2;
        System.out.println(Arrays.toString(BruteForcesearchRange(nums, target)));
        System.out.println(Arrays.toString(SearchRange(nums, target)));
    }
    static int[] BruteForcesearchRange(int[] nums, int target){ //:| O(n)
        int[] arr = {-1, -1};

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                arr[0] = i;
                break;
            }
        }

        for(int i = nums.length - 1; i >= 0; i--){
            if(nums[i] == target){
                arr[1] = i;
                break;
            }
        }
        return arr;
    }
    static int[] SearchRange(int[] nums, int target){ // :) O(log(n))

        int[] ans = {-1, -1};
        ans[0] = leftSearch(nums, target, true);
        if(ans[0] != -1){
            ans[1] = leftSearch(nums, target, false);
        }

        return ans;

    }

    static int leftSearch(int[] nums, int target, boolean findStartIndex){

        int ans = -1;
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if(target > nums[mid]){
                start = mid + 1;
            }else if (target < nums[mid]) {
                end = mid - 1;
            }
            else{
                ans = mid;
                if(findStartIndex){
                    end = mid - 1;
                }
                else{
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}

