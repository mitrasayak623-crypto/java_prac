
import java.io.*;

class Main {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int n = Integer.parseInt(br.readLine());

        String[] arr = br.readLine().split(" ");

        Node head = null;
        Node tail = null;

       
        for (int i = 0; i < n; i++) {

            int value = Integer.parseInt(arr[i]);

            Node newNode = new Node(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } 
            else {
                newNode.prev = tail;
                tail.next = newNode;
                tail = newNode;
            }
        }

        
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
