class Solution {
    public long extremumRatioSum(int[] nums) {
        int n=nums.length;
        int cnt=1;
        long ans=0;
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]){
                cnt++;
            }else{
                ans+=(long)cnt*(cnt+1)/2;
                cnt=1;
            }
        }
        ans+=(long)cnt*(cnt+1)/2;
        return ans;
    }
}