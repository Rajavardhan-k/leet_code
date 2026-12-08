class Solution {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int count=0;
        for(int i=nums.length-1;i>=2;i--){
            int j=0;
            int k=i-1;
            while(j<k){
                if(nums[j]+nums[k]>nums[i]){
                    for (int m=j;m<k;m++) {
                        count++;
                    }
                    k--;
                }
                else{
                    j++;
                }
            }
        }
        return count;
    }
}