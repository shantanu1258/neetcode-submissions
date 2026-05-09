class Solution {
    public int maxArea(int[] heights) {
        if(heights.length==0 | heights.length==1){
            return 0;
        }
        if(heights.length==2){
            return Math.min(heights[0],heights[1]);
        }
        int l=0, r=heights.length-1, count =0, maxArea=0;
        while(l<r){
            var cl = r-l;
            var area = Math.min(heights[l],heights[r])*cl;
            maxArea = Math.max(area, maxArea);

            if(heights[l]<heights[r]){
                l++;
            }else{
                r--;
            }
            count++;
        }
        System.out.println(count);
        return maxArea;
    }
}
