
class Main {

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static void main(String[] args) {

        
        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);
        Node tail = new Node(50);

       
        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = tail;

       
        second.prev = head;
        third.prev = second;
        fourth.prev = third;
        tail.prev = fourth;

       
        Node newHead = new Node(5);

        newHead.next = head;
        head.prev = newHead;
        head = newHead;

        
        Node newTail = new Node(60);

        tail.next = newTail;
        newTail.prev = tail;
        tail = newTail;

        
        Node cur = head;

        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.next;
        }

        System.out.println();

      
        cur = tail;

        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.prev;
        }
    }
}
