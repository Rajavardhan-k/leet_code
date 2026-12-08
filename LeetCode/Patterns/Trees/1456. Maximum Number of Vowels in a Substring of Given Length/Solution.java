class Solution {
    public int maxVowels(String s, int k) {
        int max=0;
        for (int i=0;i<=s.length()-k;i++) {
            int count=0;
            for (int j=i;j<i+k;j++) {
                char c=s.charAt(j);
                if (c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
                    count++;
                }
            }
            max=Math.max(max,count);
        }
        return max;
    }
}