class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        if(nums[0]>1){
            return 1;
        }
        if(nums.length==1&&nums[0]!=1){
            return 1;
        }
        if(nums.length==1&&nums[0]==1){
            return 2;
        }
        boolean foundOne = false;
        for (int num : nums) {
            if (num == 1) {
                foundOne = true;
                break;
            }
        }
        if (!foundOne) {
            return 1;
        }
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > 0 && nums[i + 1] != nums[i] && nums[i + 1] != nums[i] + 1) {
                return nums[i] + 1;
            }
        }
        if (nums[nums.length - 1] <= 0) {
            return 1;
        }
        return nums[nums.length - 1] + 1;
    }
}