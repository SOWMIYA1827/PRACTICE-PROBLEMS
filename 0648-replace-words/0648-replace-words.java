
class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    TrieNode root = new TrieNode();

    // INSERT
    void insert(String word) {

        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);
            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEnd = true;
    }

    // REPLACE WORDS
    String[] replaceWordsArray(String[] words) {

        String[] result = new String[words.length];

        for (int i = 0; i < words.length; i++) {

            String word = words[i];
            TrieNode current = root;

            StringBuilder prefix = new StringBuilder();

            boolean found = false;

            for (int j = 0; j < word.length(); j++) {

                char ch = word.charAt(j);
                int index = ch - 'a';

                if (current.children[index] == null) {
                    break;
                }

                current = current.children[index];
                prefix.append(ch);

                if (current.isEnd) {
                    result[i] = prefix.toString();
                    found = true;
                    break;
                }
            }

            if (!found) {
                result[i] = word;
            }
        }

        return result;
    }

    public String replaceWords(List<String> dictionary, String sentence) {

        // Insert dictionary words
        for (int i = 0; i < dictionary.size(); i++) {
            insert(dictionary.get(i));
        }

        // Split sentence
        String[] words = sentence.split(" ");

        // Replace words
        String[] result = replaceWordsArray(words);

        // Join sentence
        return String.join(" ", result);
    }
}
