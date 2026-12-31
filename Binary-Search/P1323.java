import java.util.Arrays;

public class P1323 {
    public static void main(String[] args) {
        int[] arr = {9, 9, 9, 6};
        int nums= 9669;
        System.out.println(Arrays.toString(arr));
        maxno(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println();
        System.out.println(count(nums));
        System.out.println();
        System.out.println(nums);
        System.out.println(maxno(nums));
    }
    static void maxno(int[] arr){
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 9){
                arr[i] = 9;
                return ;
            }
        }
    }
    // with pure maths
    static int maxno(int num){
       int temp = num;
        int place = 0;
        int sixIndex = -1;

        while (temp > 0) {
            if (temp % 10 == 6) {
                sixIndex = place; // Keeps overwriting until the leftmost 6
            }
            temp /= 10;
            place++;
        }

        // If no 6 was found, return num as is
        if (sixIndex == -1) {
            return num;
        }

        return num + 3 * (int) Math.pow(10, sixIndex);
    }
    static int count(int num){
        int count = 0;
        while (num > 0) {
            count++;
            num /= 10;
        }
        return count;
    }
}

