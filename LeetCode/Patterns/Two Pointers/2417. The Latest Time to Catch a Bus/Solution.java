class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        Arrays.sort(buses);
        Arrays.sort(passengers);
        int p=0;
        int count=0;
        for (int j=0;j<buses.length;j++) {
            count=0;
            for (int i=0; i<capacity;i++) {
                if (p<passengers.length&&passengers[p]<=buses[j]) {
                    p++;
                    count++;
                } else {
                    break;
                }
            }
        }
        int ans;
        if (count<capacity) {
            ans=buses[buses.length-1];
        } else {
            ans=passengers[p-1];
        }
        while (p>0&&passengers[p-1]==ans) {
            ans--;
            p--;
        }
        return ans;
    }
}
