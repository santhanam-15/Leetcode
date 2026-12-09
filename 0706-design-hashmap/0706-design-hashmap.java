class MyNode {
    int k;
    int v;
    MyNode next;

    MyNode(int k, int v) {
        this.k = k;
        this.v = v;
    }
}

class MyHashMap {
    MyNode root;

    public MyHashMap() {
        root = new MyNode(-1, -1);
    }

    public void put(int key, int value) {
        MyNode curr = root;
        while (curr.next != null) {
            if (curr.next.k == key) {
                curr.next.v = value;
                return;
            }
            curr = curr.next;
        }
        curr.next = new MyNode(key, value);
    }

    public int get(int key) {
        MyNode curr = root;
        while (curr.next != null) {
            if (curr.next.k == key) {
                return curr.next.v;
            }
            curr = curr.next;
        }
        return -1;
    }

    public void remove(int key) {
        MyNode curr = root;
        while (curr.next != null) {
            if (curr.next.k == key) {
                curr.next = curr.next.next;
                return;
            }
            curr = curr.next;
        }
    }
}
