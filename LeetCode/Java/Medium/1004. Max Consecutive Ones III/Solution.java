class Solution {
    public int longestOnes(int[] nums, int k) {
        int count = 0;
        int i = 0;
        int j = 0;
        int temp = 0;
        int maxcount = 0;
        while (j<nums.length) {
            if (nums[j]==0) {
                count++;
            }
            while (count>k) {
                if (nums[i]==0) {
                    count--;
                }
                i++;
            }
            maxcount=j-i+1;
            if (maxcount>temp) {
                temp = maxcount;
            }
            j++;
        }
        return temp;
    }
}
