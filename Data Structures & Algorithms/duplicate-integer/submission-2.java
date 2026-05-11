class Solution {
    public boolean hasDuplicate(int[] nums) {
       Set<Integer> a = new HashSet<Integer>();
        for (int i:nums){
            if(!a.add(i)){
                return true;
            }
        }
        return false;
    }
}