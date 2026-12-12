import java.uticlass Solution {
    public int[] mostCompetitive(int[] nums, int k) {
        Stack<Integer> st = new Stack<>();
        int n = nums.length;
        
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty()&&nums[i]<st.peek()&&(st.size()-1+(n - i))>=k) {
                st.pop();
            }
            if (st.size()<k) {
                st.push(nums[i]);
            }
        }
        int[] ans=new int[k];
        for (int i=k-1;i>=0;i--) {
            ans[i]=st.pop();
        }
        return ans;
    }
}