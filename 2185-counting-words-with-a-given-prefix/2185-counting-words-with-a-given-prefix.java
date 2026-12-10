class TrieNode{
  TrieNode[] children;
  boolean isEnd ;
  int prefixcount ;

  TrieNode(){
    children = new TrieNode[26];
    isEnd = false ;
    prefixcount = 0 ;
  }
}

class Solution {
    TrieNode root ;

     public void insert(String word){
      TrieNode current = root ;
      word = word.toLowerCase();

      for(int i=0 ; i<word.length() ; i++){
        char ch = word.charAt(i);
        int index = ch - 'a' ;

        if(current.children[index] == null){
          current.children[index] = new TrieNode();
        }

        current = current.children[index];
        current.prefixcount++;
      }
      current.isEnd = true ;
    }

    public int prefixCount(String[] words, String word) {
      root = new TrieNode();
      
      TrieNode current = root ;

      for(int i=0 ; i<words.length ; i++){
        insert(words[i]);
      }

      word = word.toLowerCase();

      for(int i=0 ; i<word.length() ; i++){
        char ch = word.charAt(i);
        int index = ch - 'a' ;

        if(current.children[index] == null){
          return 0;
        }
        current = current.children[index];
      }
      return current.prefixcount ;

    }
}