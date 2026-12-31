public class P1672 {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 5},
            {7, 3},
            {3, 5}
        };
        System.out.println(maximumWealth(arr));
    }
    static int sum(int[] arr){
        int sum = 0;
        for(int el : arr){
            sum+= el;
        }
        return sum;
    }
    static int maximumWealth(int[][] arr){
        int maxWealth = 0;
        for(int[] el : arr){
            int ans = sum(el);
            if(ans > maxWealth){
                maxWealth = ans;
            }
        }
        return maxWealth;
    }
}
