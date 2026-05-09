class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> a = new HashMap<Integer,Integer>();
        for (int i:nums){
            if(a.get(i)!=null){
                return a.get(i).equals(1);
            }
            a.put(i,1);
        }
        return false;
    }
}