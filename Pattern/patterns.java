public class patterns {
    // steps for printing any pattern:
    // The outer loop will run till the number of rows.
    // The inner loop will run till number of col.
    // Identify the for every row how may col is required.
    // Try to make an relation between the row and the col.
    // print the polygon and then try to cut it down until the desier shap you get.
    // Check the pattern which you have to print.
    public static void main(String[] args) {
       pattern15(4);

    }
    static void pattern1(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col < n; col++){
                System.out.print("* ");
            }
             System.out.println();
        }
    }
    static void pattern2(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col <= row; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattren3(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col < n - row; col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    static void pattern4(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col <= row; col++){
                System.out.print(col + 1 + " ");
            }
            System.out.println();
        }
    }
    static void pattern5(int n){
     for(int row = 0; row < 2*n; row++){
        int totalcolInRow = row > n ? 2*n - row : row;
        for(int col = 0; col < totalcolInRow; col++){
            System.out.print("* ");
        }
        System.out.println();
     }
    }
    static void pattern6(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col < n; col++){
                if(row + col >= n - 1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void pattern7(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col < n; col++){
                if(col - row >= 0){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    static void pattern8(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col < 2*n - 1; col++){
                if(row + col <= n / 2 || col - row >= n){
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
    static void pattern9(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col < 2*n - 1; col++){
                if(row - col >= 1 || row + col >= 2*n - 1){
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
    static void pattern10(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col < 2*n - 1; col++){
                if(row + col <= n / 2 || col - row >= n){
                    System.out.print("   ");
                }
                else{
                    System.out.print(" * ");
                }
            }
            System.out.println();
        }
    }
    static void pattern11(int n){
        for(int row = 0; row < n; row++){
            for(int col = 0; col < 2*n - 1; col++){
                if(row - col >= 1 || row + col >= 2*n - 1){
                    System.out.print("   ");
                }
                else{
                    System.out.print(" * ");
                }
            }
            System.out.println();
        }
    }
    static void pattern12(int n){
        int mid = n / 2 + 1;
         for(int row = 0; row < 2*n - 1; row++){
            for(int col = 0; col < 2*n - 1; col++){
               if(row + col <= mid || row - col >= mid || col - row >= mid || row + col >= 3*mid){
                System.out.print("   ");
               }
               else{
                System.out.print(" * ");
               }
            }
            System.out.println();
        }
    }
    static void pattern13(int n){
        for(int row = 1; row <= n; row++){
            for(int spacer = 1; spacer <= n - row; spacer++){
                System.out.print("  ");
            }
            for(int col = row; col >= 1; col--){
                System.out.print(col + " ");
            }
            for(int col = 2; col <= row; col++){
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
    static void pattern14(int n) {
         for (int row = 1; row <= 2 * n - 1; row++) {
            
        int checkcolInRow = row > n ? 2 * n - row : row;

        // 1. Spaces (always n - checkcolInRow)
        for (int spacer = 1; spacer <= n - checkcolInRow; spacer++) {
            System.out.print("  ");
        }

        // 2. Descending numbers (from checkcolInRow down to 1)
            for (int col = checkcolInRow; col >= 1; col--) {
                System.out.print(col + " ");
            }

            // 3. Ascending numbers (from 2 up to checkcolInRow)
            for (int col = 2; col <= checkcolInRow; col++) {
                System.out.print(col + " ");
            }

            System.out.println();
        }
    }
    static void pattern15(int n){
        int originaln = n;
       n = 2 *n - 2;
       for(int row = 0; row <= n; row++){
        for(int col = 0; col <= n; col++){
            int atEveryIndex = originaln - Math.min(Math.min(row, col), Math.min(n - row, n - col));
            System.out.print(atEveryIndex + " ");
        }
        System.out.println();
       }
    }
}


/*   0 1 2 3 4 5 6 7 8
 0   * * * * * * * * *
 1   * * * * * * * * *
 2   * * * * * * * * *
 3   * * * * * * * * *
 4   * * * * * * * * *
 5   * * * * * * * * *
 6   * * * * * * * * *
 7   * * * * * * * * *
 8   * * * * * * * * *
 */


 /*
    static void pattern14(int n){
        for(int row = 1; row <= 2*n - 1; row++){
            int checkcolInRow = row > n ? row % n : row;
            if(row <= n){
                for(int spacer = 1; spacer <= n - row; spacer++){
                    System.out.print("  ");
                }
                for(int col = row; col >= 1; col--){
                    System.out.print(col + " ");
                }
                for(int col = 2; col <= row; col++){
                    System.out.print(col + " ");
                }
            }
            else{
                // Apply the spacer..
                for(int spacer = row % n; spacer>= 1; spacer--){
                    System.out.print("  ");
                }
                for(int col = n - row % n; col >= 1; col--){
                    System.out.print(col + " ");
                }
                for(int col = 2; col <= n - row % n; col++){
                    System.out.print(col + " ");
                }
            }
            System.out.println();
        }
    }

 */
