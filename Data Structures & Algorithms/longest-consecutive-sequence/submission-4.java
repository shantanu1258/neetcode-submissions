class Solution {
    public int longestConsecutive(int[] nums) {
        int longest =0;
        if(nums.length==0){
            return longest;
        }
        HashSet<Integer> numsSet = new HashSet<>();

        for(int num:nums){
            numsSet.add(num);
        }
        for (int i=0;i<nums.length;i++){
            int curr = nums[i];
            if(!numsSet.contains(curr-1)){
                int currConCount = 1;
                while(numsSet.contains(curr+1)){
                    currConCount+=1;
                    curr+=1;
                }
                if(currConCount>longest){
                    longest=currConCount;
                }
            }
        }

        return longest;
        
    }
}
