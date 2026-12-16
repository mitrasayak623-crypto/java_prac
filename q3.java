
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

       
        int x = 25;
        int p = 1;

     
        Node cur = head;

        for (int i = 0; i < p; i++) {
            cur = cur.next;
        }

      
        Node newNode = new Node(x);

        newNode.prev = cur;
        newNode.next = cur.next;

        if (cur.next != null) {
            cur.next.prev = newNode;
        }

        cur.next = newNode;

       
        if (newNode.next == null) {
            tail = newNode;
        }

        
        cur = head;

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
