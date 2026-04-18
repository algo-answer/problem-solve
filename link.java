public class link{
    static class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
     public static void addfirst(int data){
         Node newnode = new Node(data);
        if(head==null){
            head = tail = newnode;
            return ;
        }
       
        newnode.next = head;
        head = newnode;
     }
     public static void addlast(int data){
         Node newnode = new Node(data);
        if(head==null){
            head = tail = newnode;
            return ;
        }
        
        tail.next = newnode;
        tail = newnode;
     }
     public static void reverse(){
        Node prev = null;
        Node curr = head = tail ;
        Node next;
        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
     }
     public static void main(String args[]){
        link ll = new link();
        ll.addfirst(3);
        ll.addfirst(4);
        ll.addfirst(1);
        ll.addlast(5);
        ll.addlast(6);
        ll.reverse();
     }

}