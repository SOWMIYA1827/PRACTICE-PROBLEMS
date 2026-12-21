
class Solution {
    public String convert(String s, int numRows) {

        if(numRows == 1 || numRows >= s.length()) {
            return s;
        }

        char[][] store = new char[numRows][s.length()];

        int row = 0;
        int col = 0;

        boolean down = true;

        for(int i = 0; i < s.length(); i++) {

            store[row][col] = s.charAt(i);

            if(down) {
                row++;

                if(row == numRows) {
                    row = row - 2;
                    col++;
                    down = false;

                    if(row == 0){
                        down = true ;
                    }
                }
            }
            else {
                row--;
                col++;

                if(row == 0) {
                    down = true;
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < store.length; i++) {
            for(int j = 0; j < store[0].length; j++) {

                if(store[i][j] != '\0') {
                    sb.append(store[i][j]);
                }
            }
        }

        return sb.toString();
    }
}
