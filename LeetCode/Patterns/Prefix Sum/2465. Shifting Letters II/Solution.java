class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n=s.length();
        int[] diff =new int[n+1];
        for (int[] shift : shifts) {
            int st=shift[0];
            int e=shift[1];
            int dir=shift[2];
            if (dir==1) {
                diff[st]+=1;
                diff[e+1]-=1;
            } else {
                diff[st]-=1;
                diff[e+1]+=1;
            }
        }
        StringBuilder sb = new StringBuilder(n);
        int runningShift=0;
        for (int i=0;i<n;i++) {
            runningShift+=diff[i];
            int netShift=((runningShift%26)+26)%26;
            char shiftedChar=(char)('a'+(s.charAt(i)-'a'+netShift)%26);
            sb.append(shiftedChar);
        }
        return sb.toString();
    }
}