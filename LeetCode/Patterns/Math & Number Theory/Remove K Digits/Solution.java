class Solution {
    public String removeKdigits(String nums, int k) {
        if (k >= nums.length()) return "0";
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < nums.length(); i++) {
            char current = nums.charAt(i);
            // Pop larger digits from the stack while we still have removals left
            while (!st.isEmpty() && k > 0 && st.peek() > current) {
                st.pop();
                k--;
            }
            st.push(current);
        }        
        // If k > 0, remove remaining digits from the end (largest digits)
        while (k > 0 && !st.isEmpty()) {
            st.pop();
            k--;
        }        
        // Build the result from the stack
        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        sb.reverse();       
        // Remove leading zeros
        while (sb.length() > 1 && sb.charAt(0) == '0') {
            sb.deleteCharAt(0);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }
}