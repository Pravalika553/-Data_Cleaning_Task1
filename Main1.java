import java.util.*;
class Main1 {
    class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }
    Node head = null;
    void addFront(int val) {
    Node n = new Node(val);
        if (head == null) {
            head = n;
        } else {
            n.next = head;
            head = n;
        }
    }
    void display() {
        if (head == null) {
            System.out.println("LinkedList is empty");
            return;

        }
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }

    void addEnd(int val) {
        Node newnode = new Node(val);
        if (head == null) {
            head = newnode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newnode;
        }

    }

    void sum() {
        int totalSum = 0;
        Node temp = head;

        while (temp != null) {
            totalSum += temp.val;
            temp = temp.next;
        }

        System.out.println("Sum of linked list elements: " + totalSum);
    }

    void insertpos(int val, int pos) {
        Node newnode = new Node(val);

        if (pos == 1) {
            newnode.next = head;
            head = newnode;
            return;
        }

        Node temp = head;
        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Position out of bounds");
            return;
        }

        newnode.next = temp.next;
        temp.next = newnode;
    }

    void minmax() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        int min = head.val;
        int max = head.val;

        Node temp = head;
        while (temp != null) {
            if (temp.val < min) {
                min = temp.val;
            }
            if (temp.val > max) {
                max = temp.val;
            }
            temp = temp.next;
        }

        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
    }

    void count() {
        if (head == null) {
            System.out.println("List is empty");
        }
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        System.out.println("count:" + count);
    }

    public static void main(String[] args) {
        Main1 m = new Main1();
        m.addFront(5);
        m.addFront(6);
        m.addEnd(3);
        m.display();
        m.sum();
        m.insertpos(4, 2);
        m.display();
        m.minmax();
        m.count();
    }
}