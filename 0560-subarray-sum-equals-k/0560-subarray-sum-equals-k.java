class Solution {
     public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> h = new HashMap<>();
        
        int sum =0;
        int count =0;
        h.put(0,1);
        for(int x:nums){
             sum = sum+x;
            if(h.containsKey(sum-k)){
                 count= count +h.get(sum-k);
                
                
            }
           
                h.put(sum, h.getOrDefault(sum, 0)+1);
        }
    return count;












    //     HashMap<Integer, Integer> h = new HashMap<>();
    //     int sum = 0;
    //     int count = 0;

    //     h.put(0, 1); // important // 0 occured once

    //     for (int num : nums) {
    //         sum += num;

    //         if (h.containsKey(sum - k)) {
    //             count += h.get(sum - k);
    //         }

    //         h.put(sum, h.getOrDefault(sum, 0) + 1);
    //     }

    //     return count;
    }
}