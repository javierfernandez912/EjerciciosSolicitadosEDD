public class TrieNode {
    TrieNode[] chars;

    TrieNode(int end) {
        chars = new TrieNode[end + 1]; 
    }

    TrieNode getValueAt(int pos) {
        return chars[pos];
    }

    void setValueAt(int pos, TrieNode newNode) {
        chars[pos] = newNode;
    }
}