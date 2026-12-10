class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int m = operations.length;
        int n = nums.length ;

        HashMap<Integer , Integer> store = new HashMap<>();

        for(int i=0 ; i<n ; i++){
            store.put(nums[i] , i);
        }

        for(int i=0 ; i<m ; i++){
            int find = operations[i][0];
            int replace = operations[i][1];

            if(store.containsKey(find)){
                int index = store.get(find);
                store.remove(find);
                store.put(replace,index);
            }
        }

         int[] arr = new int[n];

         for(Map.Entry<Integer , Integer> i : store.entrySet()){
            int value = i.getKey();
            int index = i.getValue();

            arr[index] = value ;
         }
        
         return arr ;
      
    }
}