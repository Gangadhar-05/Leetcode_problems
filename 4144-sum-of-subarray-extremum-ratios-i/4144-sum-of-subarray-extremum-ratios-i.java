class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                int mn=Integer.MAX_VALUE;
                int mx=Integer.MIN_VALUE;
                for(int k=i;k<=j;k++){
                    mn=Math.min(mn,nums[k]);
                    mx=Math.max(mx,nums[k]);
                }
                ans+=(double)mx/mn;
            }
        }
        return ans;
    }
}