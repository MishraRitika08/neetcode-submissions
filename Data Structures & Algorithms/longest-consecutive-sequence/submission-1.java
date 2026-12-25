class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        Set<Integer> set = new HashSet<>();
        for(int i : nums) set.add(i);
        int max = 0;

        for(int i: set){
            if(!set.contains(i-1)){
                //start 
                int curr = i;
                int len = 1;
                while(set.contains(curr + len)){
                    len++;
                }
                max = Math.max(len, max);
            }
        }
        return max;
    }
}