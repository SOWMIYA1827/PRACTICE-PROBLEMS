class Solution {
    public int countPrefixes(String[] words, String s) {
        
      HashMap<String , Integer> store = new HashMap<>();

      for(String map : words){
        store.put(map , store.getOrDefault(map,0)+1);
      }

      StringBuilder result = new StringBuilder();
      int count = 0 ;

      for(int i=0 ; i<s.length() ; i++){
          char ch = s.charAt(i);
          result.append(ch);

          if(store.containsKey(result.toString())){
            count += store.get(result.toString());
          }
      }

      return count ;
    }
}