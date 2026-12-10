class TrieNode {
    TrieNode[] children;
    boolean isEnd;
    int prefixcount;

    TrieNode() {
        children = new TrieNode[26];
        isEnd = false;
        prefixcount = 0;
    }
}

class Solution {
    TrieNode root;

    void insert(String word) {
        TrieNode current = root;
        word = word.toLowerCase();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
            current.prefixcount++;
        }
        current.isEnd = true;
    }

    boolean isvalid(String word) {
        TrieNode current = root;
        word = word.toLowerCase();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            int index = ch - 'a';

            if (current.children[index] == null) {
                return false;
            }

            current = current.children[index];

            if (!current.isEnd) {
                return false;
            }
        }
        return true;
    }

    public String longestWord(String[] words) {
        root = new TrieNode();

        for (String word : words) {
            insert(word);
        }

        String result = "";

        for (String word : words) {
            if (isvalid(word)) {
                if (word.length() > result.length()) {
                    result = word;
                } else if (word.length() == result.length() && word.compareTo(result) < 0) {
                    result = word;
                }
            }
        }
        return result;

    }
}
