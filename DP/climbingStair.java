package DP;

import java.util.*;

public class climbingStair{
    public static int climbStairs(int n, int[] ways){
        
        if(n==0){
            return 1;
        }
        if(n<0){
            return 0;
        }
        if(ways[n]!= -1){//already calculated
            return ways[n];
        }
        ways[n] = climbStairs(n-1,ways) + climbStairs(n-2,ways);
        return ways[n];

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] ways = new int [n+1];
        Arrays.fill(ways, -1); // Starting me arrays me har index -1 jaaake fill ho jayega

        int ans = climbStairs(n,ways);
        System.out.println(ans);
    }
}
