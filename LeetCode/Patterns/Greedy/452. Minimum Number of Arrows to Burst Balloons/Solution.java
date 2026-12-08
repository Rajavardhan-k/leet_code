class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points,(a,b)->Integer.compare(a[0],b[0]));
        int count=0;
        int l=points[0][1];
        for(int i=1;i<points.length;i++){
            if(points[i][0]<=l){
                count++;
                l=Math.min(l,points[i][1]);
            }
            else{
                l=points[i][1];
            }
        }
        return points.length-count;
    }
}