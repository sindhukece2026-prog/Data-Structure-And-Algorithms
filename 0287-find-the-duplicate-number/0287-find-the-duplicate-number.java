class Solution {
    public int findDuplicate(int[] nums) {
        HashMap<Integer, Integer> h = new HashMap<>();
        for (int x : nums) {
            if (h.containsKey(x)) {
                return x;
            } else {
                h.put(x, 1);
            }
        }
        return 0;

        //     HashMap<Integer, Integer> h=new HashMap<>();
        //     for(int i:nums){
        //         if(h.containsKey(i)){
        //            return i;
        //         }
        //         else{
        //             h.put(i,1);
        //         }
        //     }
        //     return 0;
    }
}