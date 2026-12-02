class Solution {
    public int maximumUniqueSubarray(int[] nums) {
         int n = nums.length ;

        HashSet<Integer> store = new HashSet<>();
        int left = 0 ;
        int sum = 0 ;
        int maxsum = 0 ;
        for(int right=0 ; right<n ; right++){
           
            while(store.contains(nums[right])){
                 sum -= nums[left];
                 store.remove(nums[left]);
                left++;
            }
            store.add(nums[right]);
              sum += nums[right];
            maxsum = Math.max(maxsum , sum);
        }
        return maxsum ;
    }
}