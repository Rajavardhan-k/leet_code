class Solution {
    public boolean validPalindrome(String s) {
        int i=0;
        if(s.length()<=2){
            return true;
        }
        int count=0;
        int j=s.length()-1;
        boolean pal=false;
        while(i<j){
            if(s.charAt(i)==s.charAt(j)){
                pal=true;
                i++;
                j--;
            }
            else{
                count++;
                if(count>1){
                    pal=false;
                    break;
                }
                if (s.charAt(i+1)==s.charAt(j)&&(i+1>=j-1||s.charAt(i+2)==s.charAt(j - 1))) {
                    i++;
                } 
                else if (s.charAt(i)==s.charAt(j-1)) {
                    j--;
                }
                else{
                    pal=false;
                    break;
                }
            }
        }
        return pal;
    }
}