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

    void dfs(TrieNode current , StringBuilder prefix , List<String> result){
        if(current.isEnd){
          result.add(prefix.toString());
          if(result.size() == 3){
            return;
          }
        }

        for(int i=0 ; i<26 ; i++){
           if(current.children[i] != null){
            char ch = (char) ('a' + i);
            prefix.append(ch);

            dfs(current.children[i] , prefix , result);

            if(result.size() == 3){
              return;
            }

            prefix.deleteCharAt(prefix.length()-1);
           }
        }
    }

    List<List<String>> suggestions(String word){
      List<List<String>> store = new ArrayList<>();

      TrieNode current = root ;
      StringBuilder prefix = new StringBuilder();

      for(int i=0 ; i<word.length() ; i++){
        char ch = word.charAt(i);
        int index = ch - 'a' ;

        prefix.append(ch);
        if(current == null || current.children[index] == null){
          store.add(new ArrayList<>());
          current = null ;
          continue;
        }

        current = current.children[index];

        List<String> result = new ArrayList<>();
        dfs(current , new StringBuilder(prefix.toString()) , result);
        store.add(result);
      }
      return store ;
    }

    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        root = new TrieNode();

        for(int i=0 ; i<products.length ; i++){
            insert(products[i]);
        }

        List<List<String>> result = suggestions(searchWord);
        return result ;

    }
}