// 4118. Design Ride Sharing System
// https://leetcode.com/problems/design-ride-sharing-system/
// Difficulty: Medium

class RideSharingSystem {

    class Node {
        Node prev;
        Node next;
        int val;

        Node(int val) {
            this.prev = null;
            this.next = null;
            this.val = val;
        }
    }

    class DLL {
        Node head = null;
        Node tail = null;

        Node addNode(int val) {
            Node nn = new Node(val);
            if(head != null) {
                tail.next = nn;
                nn.prev = tail;
            }
            else {
                head = nn;
            }
            tail = nn;
            return nn;
        }

        int removeFirst() {
            return removeNode(head);
        }

        int removeNode(Node toRemove) {
            Node pn = toRemove.prev;
            Node nn = toRemove.next;
            int val = toRemove.val;
            if(pn == null && nn == null) {
                head = null;
                tail = null;
            }
            else if(pn == null) {
                nn.prev = null;
                head = nn;
            }
            else if(nn == null) {
                pn.next = null;
                tail = pn;
            }
            else {
                pn.next = nn;
                nn.prev = pn;
            }
            return val;
        }
    }

    DLL riderL, driverL;
    HashMap<Integer, Node> riderMap = new HashMap<>();
    HashMap<Integer, Node> driverMap = new HashMap<>();

    public RideSharingSystem() {
        riderL = new DLL();
        driverL = new DLL();
    }

    public void addRider(int riderId) {
        riderMap.put(riderId, riderL.addNode(riderId));
    }

    public void addDriver(int driverId) {
        driverMap.put(driverId, driverL.addNode(driverId));
    }

    public int[] matchDriverWithRider() {
        if(riderMap.size() <= 0 || driverMap.size() <= 0) {
            return new int[] {-1,-1};
        }
        else {
            int riderId = riderL.removeFirst();
            int driverId = driverL.removeFirst();
            riderMap.remove(riderId);
            driverMap.remove(driverId);
            return new int[] {driverId,riderId};
        }

    }

    public void cancelRider(int riderId) {
        System.out.println("cancel");
        if(riderMap.containsKey(riderId)) {
            var riderNode = riderMap.get(riderId);
            riderMap.remove(riderId);
            riderL.removeNode(riderNode);
        }
    }
}

/**
 * Your RideSharingSystem object will be instantiated and called as such:
 * RideSharingSystem obj = new RideSharingSystem();
 * obj.addRider(riderId);
 * obj.addDriver(driverId);
 * int[] param_3 = obj.matchDriverWithRider();
 * obj.cancelRider(riderId);
 */
