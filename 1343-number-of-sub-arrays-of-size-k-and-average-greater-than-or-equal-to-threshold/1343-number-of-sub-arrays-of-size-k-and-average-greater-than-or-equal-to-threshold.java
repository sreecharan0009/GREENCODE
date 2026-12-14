class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int count=0;
        double sum=0;
        if(arr.length<k){
            return 0;
        }
        for(int i=0;i<k;i++){
            sum+=arr[i];
        }
        double avg=(double) sum/k;
        if(avg>=threshold){
            count++;
        }
        for(int i=k;i<arr.length;i++){
            sum=sum+arr[i]-arr[i-k];
            avg=(double) sum/k;
            if(avg>=threshold){
                count++;
            }
        }
        return count;
    }
}