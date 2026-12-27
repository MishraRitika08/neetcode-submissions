class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
       // int[] arr = new int[];
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        int idx = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i : nums){
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        for (int i = 0; i <= nums.length; i++) {
            list.add(new ArrayList<>());
        }

        for(int i : map.keySet()){
            list.get(map.get(i)).add(i);
        }
        for(int i = list.size() - 1; i>=0 && idx<k;i--){
            int curr = list.get(i).size();
            for(int j = curr - 1;j>=0 && idx<k;j--){
                ans[idx++] = list.get(i).get(j);
            }
        }
        return ans;        
    }
}
