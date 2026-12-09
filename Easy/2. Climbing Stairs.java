//https://leetcode.com/problems/climbing-stairs/
//Dynamic Programming (DP) with Space Optimization.
//[dp[n] = dp[n-1] + dp[n-2] This is the Fibonacci pattern.
class Solution {
    public int climbStairs(int n) {
        if(n<=2) return n;
        int a=1;
        int b=2;
        for(int i=3;i<=n;i++){
            int c=a+b;
            a=b;
            b=c;
        }
        return b;
    }
}

