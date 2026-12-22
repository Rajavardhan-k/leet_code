class Solution {
     int find(String s1,String s2,int i,int j,int memo[][]){
        if(i>=s1.length()) return s2.length()-j;
        if(j>=s2.length()) return s1.length()-i;
        if(memo[i][j]!=-1) return memo[i][j];
        if(s1.charAt(i)==s2.charAt(j)){
            memo[i][j]=find(s1,s2,i+1,j+1,memo);
        }
        else{
            find(s1,s2,i+1,j,memo);
            find(s1,s2,i,j+1,memo);
            find(s1,s2,i+1,j+1,memo);
            memo[i][j]=1+Math.min(find(s1,s2,i+1,j,memo),Math.min(find(s1,s2,i,j+1,memo),find(s1,s2,i+1,j+1,memo)));
        }
        return memo[i][j];
    }
    public int minDistance(String s1, String s2) {
        int memo[][]=new int[s1.length()][s2.length()];
        for (int[] row : memo) {
            Arrays.fill(row,-1);
        }
        return find(s1,s2,0,0,memo);
    }
}