class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
        int idx = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i : nums){
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1], b[1]));

        for(int i : map.keySet()){
            pq.offer(new int[]{ i, map.get(i)});
            if(pq.size()>k){
                pq.poll();
            }
        }
        // ArrayList<int[]> arr = new ArrayList<>();

        // for(int i : map.keySet()){
        //     arr.add(new int[]{i, map.get(i)});
        // }
        // Collections.sort(arr, (a, b)-> Integer.compare(a[1], b[1]));

        while(k-->0){
            ans[idx++] = pq.poll()[0];
           // ans[idx++] = arr.get(arr.size() - idx)[0];
        }
        return ans;        
    }
}
