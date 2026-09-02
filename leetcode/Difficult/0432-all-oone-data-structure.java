// 432. All O`one Data Structure
// https://leetcode.com/problems/all-oone-data-structure/
// Difficulty: Hard

class AllOne {

    HashMap<String, Node> nodeMap = new HashMap<>();

    class Node {
        Node prev = null;
        Node next = null;
        HashSet<String> keyMap = new HashSet<>();
        int count;

        Node(int count) {
            this.count = count;
        }

        public String toString() {
            return "(count : " + count + " , keyMap : " + keyMap +")";
        }
    }

    Node head, tail;

    public AllOne() {
        head = new Node(-1);
        tail = new Node(-1);
        head.next = tail;
        tail.prev = head;
    }

    public void inc(String key) {
        if(nodeMap.containsKey(key)) {
            var node = nodeMap.get(key);
            node.keyMap.remove(key);
            if(node.next.count == node.count+1) {
                node.next.keyMap.add(key);
            }
            else {
                var newNode = new Node(node.count+1);
                var befNode = node;
                var afterNode = node.next;
                befNode.next = newNode;
                newNode.next = afterNode;
                newNode.prev = befNode;
                afterNode.prev = newNode;
            }
            node.next.keyMap.add(key);
            nodeMap.put(key, node.next);
            if(node.keyMap.isEmpty()) {
                var prevNode = node.prev;
                var nextNode = node.next;
                prevNode.next = nextNode;
                nextNode.prev = prevNode;
            }
        }
        else {
            if(head.next == tail || head.next.count != 1) {
                var oneNode = new Node(1);
                oneNode.prev = head;
                oneNode.next = head.next;
                head.next.prev = oneNode;
                head.next = oneNode;
            }
            var oneNode = head.next;
            oneNode.keyMap.add(key);
            nodeMap.put(key, oneNode);
        }
        // System.out.println(nodeMap);
    }

    public void dec(String key) {
        var node = nodeMap.get(key);
        node.keyMap.remove(key);
        if (node.count == 1) {
            nodeMap.remove(key);
        }
        else {
            if(node.prev.count == node.count-1) {
                node.prev.keyMap.add(key);
            }
            else {
                var newNode = new Node(node.count-1);
                var befNode = node.prev;
                var afterNode = node;
                befNode.next = newNode;
                newNode.next = afterNode;
                newNode.prev = befNode;
                afterNode.prev = newNode;
            }
            node.prev.keyMap.add(key);
            nodeMap.put(key, node.prev);
        }
        if(node.keyMap.isEmpty()) {
            var prevNode = node.prev;
            var nextNode = node.next;
            prevNode.next = nextNode;
            nextNode.prev = prevNode;
        }
        // System.out.println(nodeMap);
    }

    public String getMaxKey() {
        // System.out.println("Max asked");
        if(tail.prev == head) return "";
        else return tail.prev.keyMap.iterator().next();
    }

    public String getMinKey() {
        // System.out.println("Min asked");
        if(head.next == tail) return "";
        else return head.next.keyMap.iterator().next();
    }
}

/**
 * Your AllOne object will be instantiated and called as such:
 * AllOne obj = new AllOne();
 * obj.inc(key);
 * obj.dec(key);
 * String param_3 = obj.getMaxKey();
 * String param_4 = obj.getMinKey();
 */
