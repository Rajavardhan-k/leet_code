class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        int[] arr = new int[n];
        for (int i = 0; i < bookings.length; i++) {
            for (int flight = bookings[i][0] - 1; flight <= bookings[i][1] - 1; flight++) {
                arr[flight] += bookings[i][2];
            }
        }
        return arr;
    }
}
