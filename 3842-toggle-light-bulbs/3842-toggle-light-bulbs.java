import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> store = new ArrayList<>();
        
        for (int i = 0; i < bulbs.size(); i++) {
            Integer bulb = bulbs.get(i);
            if (store.contains(bulb)) {
                store.remove(bulb);
            } else {
                store.add(bulb);
            }
        }

        Collections.sort(store);
        
        return store;
    }
}
