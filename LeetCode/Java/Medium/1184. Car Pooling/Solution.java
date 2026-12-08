class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[]r=new int[1000];
        for (int i=0;i<trips.length;i++) {
            int p=trips[i][0];
            int f=trips[i][1];
            int t=trips[i][2];
            for (int j=f;j<t;j++) {
                r[j]+=p;
                if (r[j]>capacity) {
                    return false;
                }
            }
        }
        return true;
    }
}