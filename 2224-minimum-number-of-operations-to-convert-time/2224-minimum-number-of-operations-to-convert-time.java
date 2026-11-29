class Solution {
    public int convertTime(String current, String correct) {
        int currmin = Integer.parseInt(current.substring(0,2)) * 60 + 
        Integer.parseInt(current.substring(3,5));
        int corrmin = Integer.parseInt(correct.substring(0,2)) * 60 + 
        Integer.parseInt(correct.substring(3,5));

        int diff = corrmin - currmin ;

        int count = 0 ;
        count += diff / 60 ;
        diff = diff%60 ;

        count += diff / 15 ;
        diff = diff%15 ;

        count += diff / 5 ;
        diff = diff%5 ;

        count += diff / 1 ;
        diff = diff%1 ;

      return count ;

    }
}