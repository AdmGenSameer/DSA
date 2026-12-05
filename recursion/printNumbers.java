package recursion;

public class printNumbers {
    //Print numbers from n to 1 using recursion
    // public static void getNumbers(int n){
    //     if (n==1) {
    //         System.out.println(n);
    //         return;
    //     }
    //     System.out.println(n);
        
    //     getNumbers(n-1);

    // }

    public static void getNumbers(int n){
        if (n==1) {
            System.out.println(n);
            return;
        }
        getNumbers(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        int n = 10;
        getNumbers(n);
        
    }
    
}
