class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        ArrayList<Integer> a = new ArrayList<>();
        HashMap<Integer, Integer>  h = new HashMap<>();
        for(Integer x : nums){
            if(h.containsKey(x)){
                    a.add(x);
            }
            else{
                h.put(x,1);
            }
        }
        return a;















        // List<Integer> a = new ArrayList<>();
        // HashMap<Integer, Integer> h=new HashMap<>();
        // for(Integer i:nums){
        //     if(h.containsKey(i)){
        //         a.add(i); 
        //     }
        //     else{
        //         h.put(i,1);
        //     }
        // } 
        // return a;
    }
}