class Solution {
    public boolean validPalindrome(String s) {
        int i=0;
        if(s.length()==1){
            return true;
        }
        int cou
        int j=s.length()-1;
        boolean pal=false;
        while(i<j){
            if(s.charAt(i)==s.charAt(j)){
                pal=true;
            }
            i++;
            j--;
        }
        return pal;
    }
}