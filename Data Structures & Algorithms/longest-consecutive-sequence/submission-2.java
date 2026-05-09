class Solution {
    public int longestConsecutive(int[] nums) {
        int longest=0;
        if(nums.length==0){
            return longest;
        }
        ArrayList<Integer> c = new ArrayList<>();
        c.add(nums[0]);
        longest = c.size();
        Arrays.sort(nums);
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]+1){
                c.add(nums[i]);
                if(c.size()>longest){
                    longest=c.size();
                }
            }
            else if(nums[i]==nums[i-1]){
                continue;
            }
            else{
                c = new ArrayList<>();
                c.add(nums[i]);
            }
        }
        return longest;
        
    }
}
