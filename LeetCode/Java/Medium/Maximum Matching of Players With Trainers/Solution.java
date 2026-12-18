class Solution {
    public int matchPlayersAndTrainers(int[] g, int[] s) {
        int i=0;
        int j=0;
        int c=0;
        Arrays.sort(g);
        Arrays.sort(s);
        while(i<g.length){
            j=0;
            while(j<s.length){
                if(s[j]>=g[i]){
                    c++;
                    s[j]=0;
                    break;
                }
                j++;
            }
            i++;
        }
        return c;
    }
}