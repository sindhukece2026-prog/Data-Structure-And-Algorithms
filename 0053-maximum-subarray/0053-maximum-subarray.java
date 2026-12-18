class Solution {
    public int maxSubArray(int[] nums) {
        int max=0;
        int submax=nums[0];
        for(int x:nums){
            max = Math.max(max+x, x);
            submax = Math.max(submax, max);
        }

return submax;










    //     int psum=0;
    //      int subsum=nums[0];
    //     for(int i:nums){
           
    //         psum= Math.max(psum+i, i);
    //         subsum=Math.max(subsum, psum);
    //     }
        // return subsum;
    }
}