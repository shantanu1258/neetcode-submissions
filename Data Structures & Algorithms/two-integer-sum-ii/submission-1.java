class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int s = 0;
        int e = numbers.length-1;
        int diff = target - numbers[s];
        while(numbers[s]+numbers[e]!=target){
            if(s>=e){
                s=0;
                e--;
            }else{
                s++;
            }
        }
        return new int[]{s+1,e+1};
    }
}
