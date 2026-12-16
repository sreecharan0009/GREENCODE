class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int clo=nums[0]+nums[1]+nums[2];
        for(int i=0;i<nums.length-2;i++){
        int l=i+1;
        int r=nums.length-1;
        int sum=0;
            while(l<r){
            sum=nums[i]+nums[l]+nums[r];
            if (Math.abs(sum - target) < Math.abs(clo - target)) {
                clo = sum;
            }
            if(sum>target){
                r--;
            }
            else if(sum<target){
                l++;
            }
            else{
                return sum;
            }
        }
        }
        return clo;
    }
}