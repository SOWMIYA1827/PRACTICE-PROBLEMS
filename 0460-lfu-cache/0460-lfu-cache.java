
import java.util.*;

class Node {
    int key;
    int value;
    int freq;
    Node prev;
    Node next;

    Node(int key, int value) {
        this.key = key;
        this.value = value;
        this.freq = 1;
        this.prev = null;
        this.next = null;
    }
}

class DoubleLinkedList {
    Node head;
    Node tail;

    DoubleLinkedList() {
        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    // Insert node at the beginning (MRU)
    void insert(Node node) {
        Node nextnode = head.next;

        head.next = node;
        node.prev = head;

        node.next = nextnode;
        nextnode.prev = node;
    }

    // Remove a particular node
    void remove(Node node) {
        Node prevnode = node.prev;
        Node nextnode = node.next;

        prevnode.next = nextnode;
        nextnode.prev = prevnode;
    }

    // Check whether list is empty
    boolean isEmpty() {
        return head.next == tail;
    }

    // Remove least recently used node
    Node removeLRU() {
        if (isEmpty()) {
            return null;
        }

        Node prevnode = tail.prev;
        remove(prevnode);

        return prevnode;
    }
}

class LFUCache {
    int capacity;
    int minfrequency;

    HashMap<Integer, Node> keyMap;
    HashMap<Integer, DoubleLinkedList> freqmap;

    public LFUCache(int capacity) {
        this.capacity = capacity;
        this.minfrequency = 1;

        keyMap = new HashMap<>();
        freqmap = new HashMap<>();
    }

    // Get or create a frequency list
    DoubleLinkedList getList(int frequency) {
        if (!freqmap.containsKey(frequency)) {
            freqmap.put(frequency, new DoubleLinkedList());
        }

        return freqmap.get(frequency);
    }

    // Increase node frequency
    void updatefrequency(Node node) {
        int oldfreq = node.freq;

        DoubleLinkedList oldList = freqmap.get(oldfreq);

        oldList.remove(node);

        if (oldList.isEmpty() && minfrequency == oldfreq) {
            minfrequency++;
        }

        node.freq++;

        DoubleLinkedList newlist = getList(node.freq);

        newlist.insert(node);
    }

    // Get operation
    public int get(int key) {
        if (!keyMap.containsKey(key)) {
            return -1;
        }

        Node node = keyMap.get(key);

        updatefrequency(node);

        return node.value;
    }

    // Put operation
    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        if (keyMap.containsKey(key)) {
            Node node = keyMap.get(key);

            node.value = value;

            updatefrequency(node);
            return;
        }

        if (keyMap.size() == capacity) {
            DoubleLinkedList oldlist = freqmap.get(minfrequency);

            Node removeNode = oldlist.removeLRU();

            keyMap.remove(removeNode.key);
        }

        Node newnode = new Node(key, value);

        keyMap.put(key, newnode);

        DoubleLinkedList newlist = getList(1);

        newlist.insert(newnode);

        minfrequency = 1;
    }
}
