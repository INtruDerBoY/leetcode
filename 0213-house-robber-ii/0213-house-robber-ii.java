class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
          if(nums==null|| nums.length==0)   return 0;
        if(nums.length==1) return nums[0];
        int case1=solve(nums,0,n-2);
        int case2=solve(nums,1,n-1);
        return Math.max(case1,case2);
    }
    public int solve(int[] nums,int start,int end){
        int prev1=0;
        int prev2=0;
        for(int i=start;i<=end;i++){
            int maxprofit=Math.max(prev1,nums[i]+prev2);
            prev2=prev1;
            prev1=maxprofit;
        }
        return prev1;
    }
}