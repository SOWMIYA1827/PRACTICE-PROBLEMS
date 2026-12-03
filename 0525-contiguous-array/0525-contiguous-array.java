class Solution {
    public int findMaxLength(int[] nums) {
        int n =  nums.length ;
        int maxlen = 0 ;

        HashMap<Integer , Integer> store = new HashMap<>();
        store.put(0,-1);
        int sum = 0 ;
        for(int i=0 ; i<n ; i++){
            if(nums[i] == 0){
                sum += 1 ;
            }else{
                sum -= 1 ;
            }

            if(store.containsKey(sum)){
                int len = i - store.get(sum);
                maxlen = Math.max(maxlen , len);
            }else{
                store.put(sum , i);
            }

        }
        return maxlen ;
    }
}