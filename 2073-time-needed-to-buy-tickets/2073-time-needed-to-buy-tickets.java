class Pair{
    int index ;
    int value ;

    Pair(int index , int value){
        this.index = index ;
        this.value = value ;
    }
}

class Solution {
    public int timeRequiredToBuy(int[] tickets, int k) {
        Queue<Pair> q = new LinkedList<>();

        for(int i=0 ; i<tickets.length ; i++){
            q.add(new Pair(i , tickets[i]));
        }

        int time = 0 ;
        while(!q.isEmpty()){
            Pair p = q.poll();

            p.value--;
            time++;

            if(p.index == k && p.value == 0){
                return time ;
            }

            if(p.value > 0){
                q.add(p);
            }
        }

        return time ;
    }
}