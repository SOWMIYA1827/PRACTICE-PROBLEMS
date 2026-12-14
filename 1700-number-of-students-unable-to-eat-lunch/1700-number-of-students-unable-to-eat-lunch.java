class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int zero = 0 ;
        int one = 0;
        
        int n = students.length ;

        for(int i=0 ; i<n ; i++){
            if(students[i] == 0){
                zero++;
            }
            else{
                one++;
            }
        }

        for(int i=0 ; i<n ; i++){
            if(sandwiches[i] == 0){

                if(zero == 0){
                    return one ;
                }

                zero--;
            }
            else{

                if(one == 0){
                    return zero ;
                }

                one--;
            }
        }

        return 0 ;
    }
}