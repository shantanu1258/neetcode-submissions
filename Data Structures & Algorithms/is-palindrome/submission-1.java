class Solution {
    public boolean isPalindrome(String s) {
        s = s.replaceAll("[^A-Za-z0-9]","").toLowerCase();
        int start = 0, end = s.length()-1;
        while(end>=start){
            if(s.charAt(start)==s.charAt(end)){
                start+=1;
                end-=1;
            }else{
                return false;
            }
        }
        return true;
    }
}
