class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str = new StringBuilder();

        int n = words.length ;

        for(int i=0 ; i<n ; i++){
            str.append(words[i]);

            if(str.toString().equals(s)){
                return true ;
            }
        }

        return false ;

    }
}