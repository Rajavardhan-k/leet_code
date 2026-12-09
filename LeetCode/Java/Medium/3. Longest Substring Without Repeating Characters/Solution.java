class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> vis=new HashSet<>();
        int left=0;
        int right=0;
        int max=0;
        while(right<s.length()){
            if(!vis.contains(s.charAt(right))){
                vis.add(s.charAt(right));
                right++;
            }
            else{
                vis.remove(s.charAt(left));
                left++;
            }
            max=Math.max(max,right-left);
        }
        return max;
    }
}