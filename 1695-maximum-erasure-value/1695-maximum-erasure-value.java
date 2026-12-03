class Solution {
    public int maximumUniqueSubarray(int[] nums) {
        int n = nums.length ;

        int[] prefix = new int[n];
        prefix[0] = nums[0] ;
        for(int i=1 ; i<n ; i++){
            prefix[i] = nums[i] + prefix[i-1];
        }
        HashMap<Integer , Integer> store = new HashMap<>();

        int left = 0 ;
        int maxsum = 0 ;
        int sum = 0 ;

        for(int right =0 ; right <n ; right++){
             int num = nums[right];

             if(store.containsKey(num)){
                left = Math.max(left , store.get(num)+1);
             }
             store.put(num , right);
             sum = prefix[right];

             if(left > 0){
                sum -= prefix[left-1];
             }
             maxsum = Math.max(maxsum , sum);
        }
        return maxsum ;   
    }
}