class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a,b)->Integer.compare(b[1],a[1]));
        int total=0;
        for (int[] box:boxTypes) {
            int Count=box[0];
            int units=box[1];
            if (truckSize>=Count) {
                truckSize-=Count;
                total+=Count*units;
            } else {
                total+=truckSize*units;
                break;
            }
        }
        return total;
    }
}