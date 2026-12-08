class Solution {
    public int totalFruit(int[] fruits) {
        int[] f=new int[fruits.length];
        int l=0;
        int d=0;
        int ans=0;
        for (int i=0;i<fruits.length;i++) {
            if (f[fruits[i]] == 0) {
                d++;
            }
            f[fruits[i]]++;
            while (d>2) {
                f[fruits[l]]--;
                if (f[fruits[l]] == 0) {
                    d--;
                }
                l++;
            }
            ans= Math.max(ans,i-l+1);
        }
        return ans;
    }
}