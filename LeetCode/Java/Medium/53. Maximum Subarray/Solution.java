class Solution {
    public int maxSubArray(int[] nums) {
        int max=nums[0];
        int cur=0;
        for(int i=0;i<nums.length;i++){
            cur=cur+nums[i];
            max=Math.max(cur,max);
            if(cur<0){
                cur=0;
            }
        }
        return max;
    }
}