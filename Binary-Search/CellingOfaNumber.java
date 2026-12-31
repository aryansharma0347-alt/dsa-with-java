public class CellingOfaNumber {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        int target = 10;
        System.out.println(Celling(arr, target));
        System.out.println(CellingBs(arr, target));
        System.out.println(FloorBs(arr, target));
        System.out.println(Floor(arr, target));
        System.out.println(arr[Celling(arr, target)]);
        System.out.println(arr[Floor(arr, target)]);

    }
    static int Celling(int[] arr, int target){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] >= target){
                return i;
            }
        }
        return -1;
    }
    static int CellingBs(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return mid;
            }
            if(arr[mid] > target){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return start;
    }
    static int FloorBs(int[] arr, int target){
          int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return mid;
            }
            if(arr[mid] > target){
                end = mid - 1;
            }
            else{
                start = mid + 1;
            }
        }
        return end;
    }
    static int Floor(int[] arr, int target){
        for(int i = arr.length - 1; i >= 0; i--){
            if(arr[i] <= target){
                return i;
            }
        }
        return -1;
    }
}
