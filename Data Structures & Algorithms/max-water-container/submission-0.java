class Solution {
    public int maxArea(int[] heights) {
        int l=0;
        int e = heights.length-1;
        int max = 0;
        while(l<e){
            int curr = (Math.min(heights[l],heights[e]))*(e-l);
            max = Math.max(curr, max);
            if(heights[l]<=heights[e]){
                l++;
            }
            else{
                e--;
            }
        }
        return max;

    }
}
