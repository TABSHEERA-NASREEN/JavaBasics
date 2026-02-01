package dsa;

class Node {
    int data;
    Node next;
}
class LinkedList {
    Node head;
    public void insert(int data) {
        Node node = new Node();
        node.data = data;
        node.next = null;
        if(head==null){
            head = node;
        }
        else {
            Node n = head;
            while(n.next != null) {
                n = n.next;
            }
          n.next = node;
        }
    }

    public void inserAtStart(int data) {
        Node node = new Node();
        node.data = data;
        if(head != null) {
            node.next = head;
        }
        else {
            node.next = null;
        }
        head = node;
    }

    public void insertAt(int index, int data) {
        Node node = new Node();
        node.data = data;
        Node n = head;
        if(index==0){
            inserAtStart(data);
        }
        else {
            for (int i = 0; i < index - 1; i++) {
                n = n.next;
            }
            node.next = n.next;
            n.next = node;
        }
    }
    public void deleteAt(int index) {
        Node n= head;
        if(index==0){
            head = head.next;
        }
        else {
            for (int i = 0; i < index - 1; i++) {
                n = n.next;
            }
            n.next = n.next.next;
        }
    }
    public void show() {
        Node node = head;
        while(node.next!=null){
            System.out.println(node.data);
            node = node.next;
        }
        System.out.println(node.data);
    }


}

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.inserAtStart(10);
        list.insert(18);
        list.insert(45);
        list.insert(12);
        list.inserAtStart(13);
        list.insertAt(2,15);
        list.insertAt(0,11);
        list.deleteAt(1);
        list.show();

    }
}
