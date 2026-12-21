// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {
//         Arrays.sort(nums);
//         int n = nums.length;
//         List<List<Integer>> list = new ArrayList<>();
//         for(int i=0;i<n;i++){
//             if(i > 0 && nums[i] == nums[i - 1]) continue; // duplicate i
//             int curr_element = nums[i];
//             int l=i+1;
//             int e = n-1;
            
//             while(l<e){
//                 if(nums[i]+nums[l]+nums[e]==0){
//                     List<Integer> ans = new ArrayList<>();
//                     //found triplets
//                     ans.add(nums[i]);
//                     ans.add(nums[l]);
//                     ans.add(nums[e]);
//                     list.add(ans);
//                     l++;
//                     e--;

//                      // ✅ Skip duplicates for l
//                     while(l < e && nums[l] == nums[l - 1]) l++;

//                     // ✅ Skip duplicates for e
//                     while(l < e && nums[e] == nums[e + 1]) e--;
//                 }
//                 else if(nums[i]+nums[l]+nums[e]<0){
//                     l++;
//                 }
//                 else{
//                     e--;
//                 }
//             }
//         }
//         return list;
//     }
// }

class Solution {
    public List<List<Integer>> threeSum(int[] nums) {       
        int n = nums.length;
            Set<List<Integer>> result = new HashSet<>();        
            for(int i=0;i<n;i++){
            Set<Integer> seen = new HashSet<>();

            for(int j=i+1;j<n;j++){
                int target = -nums[i];
                int needed = target - nums[j];
                if(seen.contains(needed)){
                    List<Integer> triplet = Arrays.asList(nums[i], nums[j], needed);
                    Collections.sort(triplet); // ensure uniqueness
                    result.add(triplet);
                }
                else{
                seen.add(nums[j]);

                }

            }
        }
        return new ArrayList<>(result);
    }
}

// class Solution {
//     public List<List<Integer>> threeSum(int[] nums) {       
//         int n = nums.length;
//         //List<List<Integer>> list = new ArrayList<>();
//         Set<List<Integer>> set = new HashSet<>();

//         for(int i=0;i<n;i++){             
//             for(int j=i+1;j<n;j++){
//                 for(int k=j+1;k<n;k++){
//                     if(nums[i]+nums[j]+nums[k]==0){
//                         List<Integer> ans = new ArrayList<>();
//                         //found triplets
//                         ans.add(nums[i]);
//                         ans.add(nums[j]);
//                         ans.add(nums[k]);
//                         Collections.sort(ans);
//                         set.add(ans);
//                     }
//                 }
//             }
//         }
//         return new ArrayList<>(set);
//     }
// }