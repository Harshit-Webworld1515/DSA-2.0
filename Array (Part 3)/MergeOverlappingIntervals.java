class Solution {
    public int[][] merge(int[][] intervals) {
        for (int i = 0; i < intervals.length; i++) {
            for (int j = i + 1; j < intervals.length; j++) {
                if (intervals[i][0] > intervals[j][0]) {
                    int[] temp = intervals[i];
                    intervals[i] = intervals[j];
                    intervals[j] = temp;
                }
            }
        }
        int[][] other = new int[intervals.length][2];
        int m = 0;
        other[0] = intervals[0];
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= other[m][1] && other[m][1] <= intervals[i][1]) {
                other[m][1] = intervals[i][1];
            } 
            else if (intervals[i][0] <= other[m][1] && intervals[i][1] < other[m][1]) {
                
            } else {
                m++;
                other[m][0] = intervals[i][0];
                other[m][1] = intervals[i][1];
            }
        }
        return java.util.Arrays.copyOf(other, m + 1);
    }
}
