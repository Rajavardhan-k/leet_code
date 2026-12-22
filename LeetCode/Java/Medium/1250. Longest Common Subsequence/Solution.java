class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int max=0;
        for (int i=0;i<text1.length();i++) {
            String ans="";
            int idx=i;
            for (int j=0;j<text2.length();j++) {
                int m=text1.indexOf(text2.charAt(j),idx);
                if (m!=-1) {
                    ans=ans+text2.charAt(j);
                    idx=m+1;
                }
            }
            if (ans.length()>max) {
                max=ans.length();
            }
        }
        return max;
    }
}