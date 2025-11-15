package geeksforgeeks;
class LinkedListString{
    public static void main(String[] args){

        LinkedList list = new LinkedList();
        list.addNode("a");
        list.addNode("bc");
        list.addNode("d");
        list.addNode("dcb");
        list.addNode("a");

        LinkedList list1 = new LinkedList();
        list1.addNode("cc");

        //list.print();

       Solution_LL myObj = new Solution_LL();
       boolean result = myObj.compute(list1.head);

       System.out.println(result);

    }
}

class Node{
    Node next;
    String data;
    Node(String data){
        this.data = data;
        next = null;
    }
}

class LinkedList{
    Node head;

    LinkedList(){
        head = null;
    }

    void addNode(String str){
        if(head == null){
            head = new Node(str);
        }else{
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }
            temp.next = new Node(str);
        }
    }

    void print(){
        Node temp = head;
        while(temp.next != null){
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}

class Solution_LL{
    public boolean compute(Node root){
        String s1 = "";
        Node temp = root;
        while(temp != null){
            s1 = s1 + temp.data;
            temp = temp.next;
        }

        int len = s1.length(); 
        int i = 0;
        int j = len - 1;
        while(i < j){
            if(s1.charAt(i) != s1.charAt(j)){
                return false;
            }
        }

        return true;
    }
}