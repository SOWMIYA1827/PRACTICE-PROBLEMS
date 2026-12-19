class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        String[]  words = sentence.split(" ");

        int n = words.length ;
        int m = searchWord.length();

        for(int i=0 ; i<n ; i++){
            String temp = words[i];

           if(temp.length() >= m){
               String result = temp.substring(0 ,m);

               if(result.equals(searchWord)){
                return i+1;
               }
            }
        }

        return -1 ;
    }
}