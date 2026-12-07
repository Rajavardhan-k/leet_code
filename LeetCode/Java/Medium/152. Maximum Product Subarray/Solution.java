class Solution {
    public int maxProduct(int[] nums) {
        int max=nums[0];
        int prod=1;
        for(int i=0;i<nums.length;i++){
            i
            prod=prod*nums[i];
            max=Math.max(max,prod);
        }
        return(max);
    }
}