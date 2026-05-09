class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> sumThrees = new ArrayList<>();
        
        Arrays.sort(nums);
        for (int i=0;i<nums.length;i++){
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int twoSumTarget = nums[i];
            int l = i+1, r=nums.length-1;
           ;
            while(l<r){
                int sum = nums[l]+nums[r]+twoSumTarget;
                if(sum>0){
                    r--;
                }else if(sum<0){
                    l++;
                }else{
                    List<Integer> sumThree = new ArrayList<>();
                    sumThree.add(twoSumTarget);
                    sumThree.add(nums[l]);
                    sumThree.add(nums[r]);
                    sumThrees.add(sumThree);
                    l++;
                    r--;
                    while(r>l && nums[l]==nums[l-1]){
                        l++;
                    }

                }


            }
        }
        return sumThrees;

    }
}
 