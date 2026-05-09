class Solution {
    public int maxArea(int[] heights) {
        if(heights.length==0 | heights.length==1){
            return 0;
        }
        if(heights.length==2){
            return Math.min(heights[0],heights[1]);
        }
        var maxGap = heights.length-1;
        var maxArea = 0;
        var count=0;
        while(maxGap>=1){
            var i = 0;
            System.out.println("i-"+i+" maxGap-"+maxGap);

            while(i+maxGap != heights.length){
                count++;
                var area = Math.min(heights[i],heights[i+maxGap])*maxGap;
                maxArea = Math.max(area,maxArea);
                i++;
            }
            maxGap--;
        }
        System.out.println("count-"+count);

        return maxArea;

    }
}
