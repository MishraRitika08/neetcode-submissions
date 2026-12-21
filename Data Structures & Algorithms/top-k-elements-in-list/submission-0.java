class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for( Integer i:nums){
            map.put(i, map.getOrDefault(i,0)+1);
        }
        PriorityQueue <Integer> maxHeap = new PriorityQueue<>((a,b)->map.get(b)-map.get(a));
        maxHeap.addAll(map.keySet());
        int[] ans =new int[k];
        int i=0;
        while(i<k){
            ans[i]=maxHeap.poll();
            i++;
        }
        return ans;
    }
}
