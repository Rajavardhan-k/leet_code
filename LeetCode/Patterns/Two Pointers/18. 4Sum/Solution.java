class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> arr = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            for (int b = i + 1; b < nums.length; b++) {
                if (b > i + 1 && nums[b] == nums[b - 1]) continue;
                int j = b + 1;
                int k = nums.length - 1;
                while (j < k) {
                    long sum = (long) nums[i] + nums[b] + nums[j] + nums[k];
                    if (sum == target) {
                        ArrayList<Integer> al = new ArrayList<>();
                        al.add(nums[i]);
                        al.add(nums[b]);
                        al.add(nums[j]);
                        al.add(nums[k]);
                        arr.add(al);
                        j++;
                        k--;
                        while (j < k && nums[j] == nums[j - 1]) j++;
                        while (j < k && nums[k] == nums[k + 1]) k--;
                    } else if (sum < target) {
                        j++;
                    } else {
                        k--;
                    }
                }
            }
        }
        return arr;
    }
}