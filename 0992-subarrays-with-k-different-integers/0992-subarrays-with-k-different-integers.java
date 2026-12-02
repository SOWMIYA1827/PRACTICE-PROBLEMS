class Solution {
    public int atMost(int[] nums , int k){
        if(k==0){
            return 0 ;
        }
        int left = 0 ;
        int count = 0 ;
        int n = nums.length ;
        HashMap<Integer , Integer> store = new HashMap<>();

        for(int right=0 ;right<n ; right++){
            store.put(nums[right] , store.getOrDefault(nums[right],0)+1);

            while(store.size()>k){
                int element = nums[left];
                store.put(element , store.get(element)-1);

                if(store.get(element) == 0){
                    store.remove(element);
                }
                left++;
            }
            count += right-left+1 ;
        }
        return count ;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums , k) - atMost(nums,k-1);
    }
}