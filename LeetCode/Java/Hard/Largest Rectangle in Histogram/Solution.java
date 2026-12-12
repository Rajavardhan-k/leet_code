class Solution {
    void nse(int arr[],int ans[]){
        Stack<Integer> st = new Stack<>();
        int idx = arr.length - 1;
        for (int i = arr.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[i] <= arr[st.peek()]) {
                st.pop();
            }
            if (st.isEmpty()) {
                ans[idx] = arr.length;
            } else {
                ans[idx] = st.peek();
            }
            idx--;
            st.push(i);
        }
    }
    void pse(int arr[],int ans[]){
        Stack<Integer> st = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            while (!st.isEmpty() && arr[i] <= arr[st.peek()]) {
                st.pop();
            }
            if (st.isEmpty()) {
                ans[i] = -1;
            } else {
                ans[i] = st.peek();
            }
            st.push(i);
        }
    }
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] next = new int[n];
        int[] prev = new int[n];
        nse(heights, next);
        pse(heights, prev);
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int width = next[i] - prev[i] - 1;
            int area = heights[i] * width;
            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
}