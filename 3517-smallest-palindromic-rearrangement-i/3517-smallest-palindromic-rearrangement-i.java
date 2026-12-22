class Solution {
    public String smallestPalindrome(String s) {
        int n = s.length();
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        StringBuilder first = new StringBuilder();
        StringBuilder middle = new StringBuilder();

        List<Map.Entry<Character, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort(Map.Entry.comparingByKey());

        for (Map.Entry<Character, Integer> entry : list) {
            int count = entry.getValue();
            char ch = entry.getKey();

            int value = count / 2;

            for (int i = 0; i < value; i++) {
                first.append(ch);
            }

            if (count % 2 == 1) {
                middle.append(ch);
            }
        }

        StringBuilder result = new StringBuilder();
        result.append(first);
        result.append(middle);
        result.append(first.reverse());
        return result.toString();
    }
}