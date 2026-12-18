class Solution {
    public int arrayPairSum(int[] nums) {
        Arrays.sort(nums);
        int ans=0;
        int n=nums.length/2;
        int i=0;
        int j=i+1;
        while(n>0){
            ans=ans+Math.min(nums[i],nums[j]);
            i=j+1;
            j=i+1;
            n--;
        }
        return ans;
    }
}