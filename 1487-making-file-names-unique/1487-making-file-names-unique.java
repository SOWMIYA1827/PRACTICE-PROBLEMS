class Solution {
    public String[] getFolderNames(String[] names) {
        int n = names.length ;
        HashMap<String , Integer> store = new HashMap<>() ;
        String[] result = new String[names.length];

        for(int i=0 ; i<n ; i++){
            String name = names[i];

            if(!store.containsKey(name)){
                store.put(name , 1);
                result[i] = name ;
            }
            else{
                int k = store.get(name);

                String newname = name + "(" + k + ")" ;
                while(store.containsKey(newname)){
                    k++;
                    newname = name + "(" + k + ")" ;
                }
                store.put(newname , 1);
                result[i] = newname ;
                store.put(name , k+1);
            }
        }
        return result ;
    }
}