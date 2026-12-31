public class lineraSearch {
    public static void main(String[] args) {
        int[] arr = { 18, 12, -7, 3, 14, 28 };
        int target = 14;
        // System.out.println(linear(arr, target));
        // System.out.println(Search(arr, target));
        System.out.println(Index(arr, target));
        // System.out.println(SearchInRange(arr, target, 1, 4));
        System.out.println(findMin(arr));
    }

    static int linear(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        for (int el : arr) {
            if (el == target) {
                return el;
            }
        }
        return Integer.MAX_VALUE;
    }

    static boolean Search(int[] arr, int target) {
        for (int el : arr) {
            if (el == target) {
                return true;
            }
        }
        return false;
    }

    static int Index(int[] arr, int target) {
        for (int index = 0; index < arr.length; index++) {
            if (arr[index] == target) {
                return index;
            }
        }
        return -1;
    }

    static boolean SearchInRange(int[] arr, int target, int start, int end) {
        // for(int index = start; index <= end; index++){
        // if(arr[index] == target){
        // return true;
        // }
        // }

        while (start <= end) {
            if (arr[start] == target) {
                return true;
            }
            start++;
        }
        return false;
    }

    static int findMin(int[] arr) {
        if (arr.length == 0) {
            return Integer.MIN_VALUE;
        }
        int min = arr[0];
        for (int el : arr) {
            if (el < min) {
                min = el;
            }
        }
        return min;
    }
}
