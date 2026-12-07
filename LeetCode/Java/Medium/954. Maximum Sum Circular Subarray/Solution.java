class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int min=nums[0];
        int total=0;
        int max=nums[0];
        int len1=0;
        int len2=0;
        for(int i=0;i<nums.length;i++){
            total=total+nums[i];
            len1=len1+nums[i];
            len2=len2+nums[i];
            min=Math.min(min,len1);
            max=Math.max(max,len2);
            if(len1>0){
                len1=0;
            }
            if(len2<0){
                len2=0;
            }
        }
        if(max<0){
            return max;
        }
        return Math.max(max,total-min);
    }
}