class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length() ;
		int left = 0 ;
		HashSet<Character> set = new HashSet<>();
		int maxlen = 0 ;
		
		for(int right =0 ; right < n ; right++){
		    
		    while(set.contains(s.charAt(right))){
		        char element = s.charAt(left);
		        set.remove(element);
		        left++;     
		    }
              int len = right-left+1 ;
		      maxlen = Math.max(maxlen , len);
		    set.add(s.charAt(right));
		}
		return maxlen ;
    }
}