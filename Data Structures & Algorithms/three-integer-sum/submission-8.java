class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        int n = nums.length;
        Arrays.sort(nums);// -1, 0, 1 -> -1, 0, 1 .... 0, 1 , -1
        for(int i=0;i<n;i++){
            int left = i+1;
            int right = n-1;
            while(left<right){
               
                int sum = nums[i] + nums[left] + nums[right]; 
                if(sum == 0){
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[left]);
                    list.add(nums[right]);
                    if(!ans.contains(list)) ans.add(list);
                    left++;
                    right--;

                }
                else if(sum > 0)right--;
                else left++;
            }
        }
        return ans;
    }
}
