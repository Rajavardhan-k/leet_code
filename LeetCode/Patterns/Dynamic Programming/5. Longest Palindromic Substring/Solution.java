class Solution {
    public String longestPalindrome(String s) {
        if (s==null) {
            return "";
        }
        int n=s.length();
        int start=0;
        int maxLen=1;
        for (int i=0;i<n;i++) {
            for (int j=i;j<n;j++) {
                if (j-i+1>maxLen) {
                    int left=i;
                    int right=j;
                    boolean isPalindrome=true;
                    while (left<right) {
                        if (s.charAt(left)!=s.charAt(right)) {
                            isPalindrome=false;
                            break;
                        }
                        left++;
                        right--;
                    }
                    if (isPalindrome) {
                        start=i;
                        maxLen=j-i+1;
                    }
                }
            }
        }
        return s.substring(start,start+maxLen);
    }
}
