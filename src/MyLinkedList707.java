public class MyLinkedList707 {

    Node preHead;


    public MyLinkedList707() {
        preHead = new Node();
    }


    public int get(int index) {
        Node p = this.preHead;
        while(p.next != null && index > 0) {
            index --;
            p = p.next;
        }
        if (p.next != null && index == 0) {
            return p.next.val;
        }
        return -1;
    }

    public void addAtHead(int val) {
        Node newHead = new Node();
        newHead.val = val;
        newHead.next = this.preHead.next;
        this.preHead.next = newHead;
    }

    public void addAtTail(int val) {
        Node newTail = new Node();
        newTail.val = val;
        Node p = this.preHead;
        while(p.next != null) {
            p = p.next;
        }
        p.next = newTail;
    }


    public void addAtIndex(int index, int val) {
        Node p = this.preHead;
        while(p.next != null && index > 0) {
            index--;
            p = p.next;
        }
        Node newNode = new Node();
        newNode.val = val;
        if (p.next == null && index == 0) {
            p.next = newNode;
        } else if (index == 0) {
            newNode.next = p.next;
            p.next = newNode;
        }
    }

    public void deleteAtIndex(int index) {
        Node p = this.preHead;
        while(p.next != null && index > 0) {
            index--;
            p = p.next;
        }
        if (p.next != null) {
            p.next = p.next.next;
        }
    }

    static class Node {
        public int val;
        public Node next;
    }
}
