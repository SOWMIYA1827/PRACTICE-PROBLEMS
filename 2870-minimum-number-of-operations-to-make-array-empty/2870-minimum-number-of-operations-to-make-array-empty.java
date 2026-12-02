class Solution {
    public int minOperations(int[] nums) {
        HashMap<Integer , Integer> store = new HashMap<>();

        int n = nums.length ;
        for(int i=0 ; i<n ; i++){
            store.put(nums[i] , store.getOrDefault(nums[i],0)+1);
        }

        int count = 0 ;
        for(Map.Entry<Integer , Integer> entry : store.entrySet()){
            int value = entry.getValue() ;
              
            if(value == 1){
                return -1 ;
            }

            count += (value+2)/3 ;
        }
        return count ;
    }
}