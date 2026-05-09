class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prefix = new int[nums.length];
        int[] postfix = new int[nums.length];
        int[] result = new int[nums.length];
        int j = nums.length-1;
        for(int i =0;i<nums.length;i++){
            int prefixLast;
            if(i==0){
                prefixLast = 1;
            }else{
                prefixLast= prefix[i-1];
            }
            prefix[i] = prefixLast*nums[i];
            int postFixLast;
            if(j==nums.length-1){
                postFixLast = 1;
            }else{
                postFixLast= postfix[j+1];
            }
            postfix[j] = postFixLast*nums[j];
            j--;
        }
        for (int i=0;i<nums.length;i++){
            int prefixValue = i==0? 1:prefix[i-1];
            int postfixValue = i==nums.length-1?1:postfix[i+1];
            result[i] = prefixValue*postfixValue;
        }
        return result;
    }
}  
