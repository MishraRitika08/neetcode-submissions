class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int length = 0;
        for(int num: nums){
           set.add(num);
        }

        for(int i=0;i<nums.length;i++){
            if(!set.contains(nums[i]-1)){
                //beginning
                int currlength = 1;
                int beg = nums[i];
                    while(set.contains(beg+1)){
                        currlength++;
                        beg = beg+1;
                    }
                length = Math.max(currlength, length);
            }

        }
        return length;
    }
}

