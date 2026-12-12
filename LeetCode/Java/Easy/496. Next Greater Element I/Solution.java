class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int i = nums2.length - 1;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[nums2.length];
        while (i >= 0) {
            while (!st.isEmpty() && st.peek() <= nums2[i]) {
                st.pop();
            }
            if (st.isEmpty()) {
                ans[i] = -1;
            } else {
                ans[i] = st.peek();
            }
            st.push(nums2[i]);
            i--;
        }
        int[] res = new int[nums1.length];
        for (int j = 0; j < nums1.length; j++) {
            for (int k = 0; k < nums2.length; k++) {
                if (nums1[j] == nums2[k]) {
                    res[j] = ans[k];
                    break;
                }
            }
        }
        return res;
    }
}