class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> st = new LinkedList<>();
        Queue<Integer> fd = new LinkedList<>();

        int l = students.length;

        for(int i=0 ; i<l ; i++){
            st.add(students[i]);
            fd.add(sandwiches[i]);
        }

        int count = 0 ;

        while(!fd.isEmpty()){
           int n = st.peek();
           int m = fd.peek();

           if(n == m){
            st.poll();
            fd.poll();
            count = 0 ;
           }
           else{
            int insert = st.poll();
            st.add(insert);

            count++;

            if(count == st.size()){
                break ;
            }
           
           }
        }

        return st.size();
    }
}