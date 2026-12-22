class Solution {
    int fun(int arr[][],int i,int j,int memo[][]){
        if(i>=arr.length||j>=arr[0].length) return Integer.MAX_VALUE;
        else if(i==arr.length-1&&j==arr[0].length-1) return arr[i][j];;
        if(memo[i][j]!=-1) return memo[i][j];
        int down=fun(arr,i+1,j,memo);
        int right=fun(arr,i,j+1,memo);
        memo[i][j]=arr[i][j]+Math.min(down, right);
        return memo[i][j];
    }
    public int minPathSum(int[][] arr) {
        int memo[][]=new int[arr.length][arr[0].length];
        for (int[] row : memo) {
            Arrays.fill(row,-1);
        }
        return fun(arr,0,0,memo);
    }
}