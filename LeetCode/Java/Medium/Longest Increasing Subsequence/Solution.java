class Solution {
    public int lengthOfLIS(int[] nums) {
        int count=0;
        int max=0;
        int temp;
        for(int i=0;i<nums.length;i++){
            count=0;
            temp=nums[i];
            for(int j=i+1;j<nums.length;j++){
                if(temp<nums[j]){
                    count++;
                    temp=nums[j];
                }
            }
            max=Math.max(max,count);
        }
        return max+1;
    }
}