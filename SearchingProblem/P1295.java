public class P1295 {
    public static void main(String[] args) {
        int[] arr = {12, 345, 2, 6, 7896, 0};
        System.out.println(FindNumber(arr));
        System.out.println(count(12543));
        System.out.println(findnumber(arr));
        System.out.println(IsEvenOrNot(1234));
    }
    static int FindNumber(int[] arr){
        int Ecount = 0;
        for(int el : arr){
            if(el == 0){
                continue;
            }
            if(((int) (Math.log10(el) + 1) & 1) == 0){
                Ecount++;
            }
        }
        return Ecount;
    }
    static int count(int num){
        int digit = 0;
        while (num > 0){
            num/= 10;
            digit++;
        }
        return digit;
    }
    static int findnumber(int[] arr){
        int ans = 0;
        for(int el : arr){
            if(el == 0){
                continue;
            }
            if((count(el) & 1) == 0){
                ans++;
            }
        }
        return ans;
    }
   static boolean IsEvenOrNot(int num){
        return (num & 1) == 0;
   }
}
