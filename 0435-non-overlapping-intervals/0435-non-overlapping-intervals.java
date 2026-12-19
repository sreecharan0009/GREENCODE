class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n=intervals.length;
        int cnt=1;
        Arrays.sort(intervals,(a,b)->Integer.compare(a[1],b[1]));
        int lastindx=intervals[0][1];
        for(int i=1;i<n;i++){
            if(intervals[i][0]>=lastindx){
                cnt++;
                lastindx=intervals[i][1];
            }
        }
        return n-cnt;
    }
}