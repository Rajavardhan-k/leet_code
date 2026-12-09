class Solution {
    public String breakPalindrome(String palindrome) {
        int i=0;
        if(palindrome.length()==1||palindrome.length()==0){
            return "";
        }
        char s[]=palindrome.toCharArray();
        while(i<palindrome.length()/2){
            if(s[i]=='a') i++;
            else{
                s[i]='a';
                return new String(s);

            }
        }
        s[s.length-1]='b';
        return new String(s);
    }
}