class Solution {
     public int majorityElement(int[] nums) {
        int count =0;
        int max = 0;
        int ans = 0;
        HashMap<Integer, Integer> h = new HashMap<>();
        for(int x:nums){
            if(h.containsKey(x)){
                count = h.get(x);
                count++;
                h.put(x,count);
            }
            else{h.put(x,1);
            }
        
        if(h.get(x)>max){
            max=h.get(x);
             ans = x;
        }
}
return ans;












    //     int candidate = 0;
    //     int count = 0;

    //     for (int num : nums) {
    //         if (count == 0) {
    //             candidate = num;
    //         }

    //         if (num == candidate) {
    //             count++;
    //         } else {
    //             count--;
    //         }
    //     }

    //     return candidate;
    }
}