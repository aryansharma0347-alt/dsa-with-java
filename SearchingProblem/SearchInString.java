import java.util.Arrays;

public class SearchInString {
    public static void main(String[] args) {
        String str = "Kunal";
        char ch = 'u';
        System.out.println(search(str, ch));
        System.out.println(Arrays.toString(str.toCharArray()));
    }

    static boolean search(String string, char target) {
        if (string.length() == 0) {
            return false;
        }
        // for(int i = 0; i < string.length(); i++){
        // if(string.charAt(i) == target){
        // return true;
        // }
        // }

        for (char el : string.toCharArray()) {
            if (el == target) {
                return true;
            }
        }
        return false;
    }
}
