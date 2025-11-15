package leetcode;

public class LinkedList {

    Node head = null;
    class Node{
        int data;
        Node next;

        Node(int d){
            data = d;
            next = null;
        }
    }

    void add(int d){
        if(head == null){
            head = new Node(d);
            head.next = null;
        }else{
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }

            temp.next = new Node(d);
        }
    }

    void print(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    void deleteNode(Node root, int key){
        Node temp = root;
        Node prev = null;

        if(temp != null && temp.data == key){
            head = temp.next;
            return;
        }

        if(temp != null && temp.data != key){
            prev = temp;
            temp = temp.next;
        }

        if(temp == null){
            return;
        }
        prev.next = temp.next;
    }
    public static void main(String[] args){
        LinkedList list = new LinkedList();

        list.add(2);
        list.add(4);
        list.add(6);
        list.add(8);
        list.add(10);

        list.print();

        int val = 2;
        list.deleteNode(list.head, val);

        System.out.println("After remove the node " + val);

        list.print();
    }
}
