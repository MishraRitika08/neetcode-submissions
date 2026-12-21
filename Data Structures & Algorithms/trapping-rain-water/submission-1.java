// class Solution {
//     public int trap(int[] height) {
//         int leftMax[] = new int[height.length];
//         int rightMax[] = new int[height.length];
//         leftMax[0] = height[0];
//         rightMax[height.length -1] = height[height.length -1];

//         for(int i = 1;i<height.length;i++){
//             leftMax[i] = Math.max(height[i],leftMax[i-1]);
//         }
//         for(int i = height.length-2;i>=0;i--){
//             rightMax[i] = Math.max(height[i],rightMax[i+1]);
//         }
//         int heldWater[]= new int[height.length];

//         int max = 0;

//         for(int i =0;i<height.length;i++){
//             max += Math.min(leftMax[i], rightMax[i])-height[i];
//         }
//         return max;

//     }
// }
class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int l_max = 0;
        int r_max = 0;
        int water =  0;
        int l = 0;
        int r = n-1;int i=0;
        while(l<r){
            l_max = Math.max(l_max, height[l]);
            r_max = Math.max(r_max, height[r]);

            if(l_max<=r_max){
                water += l_max-height[l];
                l++;
            }else{
                water += r_max-height[r];
                r--;
            }
        }
        // int i=0;
        // while(r_max>l_max){
        //     int  curr = Math.min(height[l_max], height[r_max])-height[i];
        //     water += (curr>0) ? curr: 0;
        //     i++;
        //     if(height[l_max]<height[r_max]){
        //         l_max++;
        //     }
        //     else{
        //         r_max--;
        //     }
        // }
        return water;
    }
}
