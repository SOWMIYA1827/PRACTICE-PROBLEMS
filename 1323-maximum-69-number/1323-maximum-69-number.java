class Solution {
    public int maximum69Number (int num) {
        
    char[] arr = String.valueOf(num).toCharArray();
    int n = arr.length ;

    for(int i=0 ; i<n ; i++){
        if(arr[i] == '6'){
            arr[i] = '9';
            break;
        }
    }

    String s = new String(arr);
     int nm = Integer.parseInt(s);
     return nm ;

    }
}