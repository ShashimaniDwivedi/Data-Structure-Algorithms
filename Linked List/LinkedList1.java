public class LinkedList1 {
    Node head;
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            next=null;
        }
    }
     public void insertAtEnd(int data){
        //created node
        Node newNode=new Node(data);
        if(head==null){
           head= newNode;
        return;}

        Node curr=head;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.next=newNode;
    }
    public void insertAtBeg(int data){
     Node newNode=new Node(data);
     
     if(head==null){
        head= newNode;
        return;
    }

     
     newNode.next=head;
     head=newNode;
    }


    public void insertAfter(int pos,int data){
        Node newNode=new Node(data);
        if(head==null){
        head= newNode;
        return;}
        Node temp=head;
        for(int i=1;i<pos;i++){
         temp=temp.next;
        }
        Node post=temp.next;
        temp.next=newNode;
        newNode.next=post;

    }
    public void deleteBeg(){
        if(head==null){System.out.println("No Element"); return;}
        head=head.next;
    }



    public void deleteEnd(){
       if(head==null){System.out.println("No Element"); return;}
       if(head.next == null) {
        head = null;
        return;
    }
       Node temp=head;
       while(temp.next.next!=null){
        temp=temp.next;
       } 
       temp.next=null;
    }


   public void deleteAfter(int pos) {
    if (head == null) {
        System.out.println("No Element");
        return;
    }

    Node temp = head;

    for (int i = 1; i < pos; i++) {
        temp = temp.next;
    }

    
   
    if (temp == null || temp.next == null) {
        System.out.println("No element after this position");
        return;
    }

    temp.next = temp.next.next;
}

public void findMiddle() {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }

    Node slow = head;
    Node fast = head;

    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }

    System.out.println("Middle element: " + slow.data);
}

public boolean hasCycle() {
    Node slow = head;
    Node fast = head;

    while (fast != null && fast.next != null) {
        slow = slow.next;       // moves 1 step
        fast = fast.next.next;  // moves 2 steps

        if (slow == fast) {
            return true;        // cycle found
        }
    }

    return false;               // no cycle
}


public void reverse() {
    Node prev = null;
    Node current = head;
    Node next;

    while (current != null) {
        next = current.next;      // save next node
        current.next = prev;      // reverse the link
        prev = current;           // move prev forward
        current = next;           // move current forward
    }

    head = prev;
}


    public void printNode(){
    Node temp=head;
    while(temp!=null){
        System.out.print(temp.data+" ");
        temp=temp.next;
    }
    System.out.println();
    }
    public static void main(String[] args) {
        LinkedList1 llist = new LinkedList1();
        llist.insertAtEnd(10);
        llist.insertAtEnd(20);
        llist.insertAtEnd(30);
        llist.insertAtEnd(40);
        llist.printNode();
        llist.insertAtBeg(5);
        llist.insertAtBeg(6);
        llist.insertAtBeg(7);
        llist.printNode();
        llist.insertAfter(3,11);
        llist.printNode();
        // llist.deleteBeg();
        // llist.deleteEnd();
        llist.deleteAfter(2);
        llist.printNode();
    }
}
