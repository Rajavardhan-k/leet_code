class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if(n>flowerbed.length) return false;
        if(n==0) return true;
        int count=0;
        int i=0;
        while(i<flowerbed.length){
            if(flowerbed[i]==1){
                i=i+2;
            }
            else if(i==flowerbed.length-1 || flowerbed[i+1]!=1){
                count++;
                flowerbed[i]=1;
                i=i+2;
            }
            else{
                i=i+3;
            }
        }
        if(count>=n){
            return true;
        }
        return false;
    }
}