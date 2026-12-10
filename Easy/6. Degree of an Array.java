//https://leetcode.com/problems/degree-of-an-array/
//Pattern: HashMap + First and Last Occurrence
class Solution {
    public int findShortestSubArray(int[] nums) {
        Map<Integer,Integer> first=new HashMap<>();
        Map<Integer,Integer> freq=new HashMap<>();
        int ans=nums.length;
        int degree=0;
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            first.putIfAbsent(n,i);
            freq.put(n,freq.getOrDefault(n,0)+1);
            int count=freq.get(n);
            if(count>degree){
                degree=count;
                ans=i-first.get(n)+1;
            }
            else if(count==degree){
                ans=Math.min(ans,i-first.get(n)+1);
            }
        }
        return ans;
    }
}
