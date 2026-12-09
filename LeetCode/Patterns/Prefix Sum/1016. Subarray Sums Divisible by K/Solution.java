class Solution {
    public int subarraysDivByK(int[] nums,int k) {
        int count=0;
        int[] prefix = new int[nums.length+1];
        for(int i=0;i<nums.length;i++){
            prefix[i+1] = prefix[i] + nums[i];
        }
        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                int sum=prefix[j+1]-prefix[i];
                if(sum%k==0) count++;
            }
        }
        return count;
    }
}