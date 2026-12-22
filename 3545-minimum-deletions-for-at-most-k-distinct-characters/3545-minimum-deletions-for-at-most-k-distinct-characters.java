class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Map.Entry<Character, Integer>> List = new ArrayList<>(map.entrySet());
        List.sort(Map.Entry.comparingByValue());

        int count = 0;
        for (Map.Entry<Character, Integer> entry : List) {

            if (map.size() > k) {
                count += entry.getValue();
                char ch = entry.getKey();
                map.remove(ch);
            }

        }

        return count;
    }
}