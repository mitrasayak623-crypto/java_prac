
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
        Node fifth = new Node(50);

      
        head.next = second;
        second.next = third;
        third.next = fourth;
        fourth.next = fifth;

        second.prev = head;
        third.prev = second;
        fourth.prev = third;
        fifth.prev = fourth;

       
        Node cur = head;

        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.next;
        }

        System.out.println();

        
        cur = fifth;

        while (cur != null) {
            System.out.print(cur.data + " ");
            cur = cur.prev;
        }
    }
}
