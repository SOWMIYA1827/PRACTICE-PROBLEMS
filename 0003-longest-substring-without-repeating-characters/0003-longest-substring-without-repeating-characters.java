class Solution {
    public int lengthOfLongestSubstring(String s) {
        	int n = s.length();
		
		int left = 0 ;
		int maxlen = 0 ;
		HashMap<Character,Integer> store = new HashMap<>();
		
		for(int right = 0 ; right < n ; right++){
		    if(store.containsKey(s.charAt(right))){
		        int value = store.get(s.charAt(right));
		        left =  Math.max(value+1,left);
		    }
		    store.put(s.charAt(right),right);
		    maxlen = Math.max(maxlen , right-left+1) ;
		   	// System.out.println(maxlen);
		}
	  return maxlen ;
    }
}