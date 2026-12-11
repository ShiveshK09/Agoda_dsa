//https://leetcode.com/problems/happy-number/
//Pattern: Fast and Slow Pointers (Floyd’s Cycle Detection Algorithm)
class Solution {
    public boolean isHappy(int n) {
        int slow=n,fast=n;
        while(fast!=1){
            slow=sum(slow);
            fast=sum(sum(fast));
            if(slow==fast) return slow==1;
        }
        return true;
    }

    private int sum(int n){
        int sum=0;
        while(n>0){
            int d=n%10;
            sum+=d*d;
            n/=10;
        }
        return sum;
    }
}
