package org.leetcode.tree;

public class Trie {

    private final static int size = 26;

    private SingleNode rootNode;

    class SingleNode {

        public boolean isEnd;

        public SingleNode[] nextLevel;

        public SingleNode() {
            nextLevel = new SingleNode[Trie.size];
        }

        public SingleNode setNextLetterArrayOn(char c) {
            int index = c - 'a';
            if (index > 25 || index < 0) {
                throw new OutOfSizeException("超出小写字母Trie树限制");
            }
            if (nextLevel[index] == null) {
                nextLevel[index] = new SingleNode();
            }
            return nextLevel[index];
        }

        public boolean isLetterExists(char c) {
            int index = c - 'a';
            return nextLevel[index] != null;
        }

        public SingleNode getCharIndex(char c) {
            int index = c - 'a';
            return nextLevel[index];
        }

        public void setEnd() {
            this.isEnd = true;
        }
    }

    public Trie() {
        rootNode = new SingleNode();
    }

    public void insert(String word) {
        SingleNode tempTrieNode = rootNode;
        char[] wordCharArray = word.toCharArray();
        for (int i = 0; i < wordCharArray.length; i++) {
            char c = wordCharArray[i];
            SingleNode node = tempTrieNode.setNextLetterArrayOn(c);
            if (i == wordCharArray.length-1) {
                tempTrieNode.setEnd();
            }
            tempTrieNode = node;
        }
    }

    public boolean search(String word) {
        SingleNode tempTrieNode = rootNode;
        char[] wordCharArray = word.toCharArray();
        for (int i = 0; i < wordCharArray.length; i++) {
            char c = wordCharArray[i];
            if (!tempTrieNode.isLetterExists(c)) {
                return false;
            }
            if (i == wordCharArray.length-1) {
                return tempTrieNode.isEnd;
            }
            tempTrieNode = tempTrieNode.getCharIndex(c);
        }
        return true;
    }

    public boolean startsWith(String prefix) {
        SingleNode tempTrieNode = rootNode;
        for (char c : prefix.toCharArray()) {
            if (!tempTrieNode.isLetterExists(c)) {
                return false;
            }
            tempTrieNode = tempTrieNode.getCharIndex(c);
        }
        return true;
    }

    static class OutOfSizeException extends RuntimeException {

        public OutOfSizeException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        String[] inputs = {"app", "apple", "search", "search", "startswith", "insert", "search"};
        for (String input : inputs) {
            trie.insert(input);
        }
        System.out.println(trie.search("apps"));
        System.out.println(trie.search("app"));
    }
}
