class LRUCache {
    private class Entry {
        int k, v;
        Entry prev, next;
        Entry(int k, int v) {
            this.k = k;
            this.v = v;
        }
    }

    private final int cap;
    private final Map<Integer, Entry> lookup;
    private final Entry front, back;

    public LRUCache(int capacity) {
        this.cap = capacity;
        this.lookup = new HashMap<>();
        this.front = new Entry(-1, -1);
        this.back = new Entry(-1, -1);
        front.next = back;
        back.prev = front;
    }

    public int get(int key) {
        Entry item = lookup.get(key);
        if (item == null) {
            return -1;
        }
        detach(item);
        insertFront(item);
        return item.v;
    }

    public void put(int key, int value) {
        Entry item = lookup.get(key);
        if (item != null) {
            item.v = value;
            detach(item);
            insertFront(item);
            return;
        }
        if (lookup.size() == cap) {
            Entry oldest = back.prev;
            detach(oldest);
            lookup.remove(oldest.k);
        }
        Entry fresh = new Entry(key, value);
        lookup.put(key, fresh);
        insertFront(fresh);
    }

    private void detach(Entry node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertFront(Entry node) {
        node.next = front.next;
        node.prev = front;
        front.next.prev = node;
        front.next = node;
    }
}
