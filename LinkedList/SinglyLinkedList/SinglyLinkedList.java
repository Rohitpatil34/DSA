public class SinglyLinkedList{

    private static class Node{
        int data;
        Node next;

         Node(int data){
            this.data = data;
            this.next = null;

        }
    }
    private Node head;
    private Node tail;
    private int size;

    public SinglyLinkedList(){
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Insertion at begining
    public void insertatbeginning(int data){
        Node newNode = new Node();
        if(head==null){
            head = newNode;
            tail = newNode; 
        }
        else{
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    public void insertatend(int data){
        if(head==null){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void insertatposition(int data , int pos){
        if(pos<0 || pos>size){
            System.out.println("Invalid syntax");
            return;
        }
        if(pos==0){
            insertatbeginning(data);
            return;
        }
        if(pos==size){
            
            insertatend(data);
            return;
        }
        Node newNode = new Node();
        Node temp = head;
        for(int i=0;i<pos-1;i++){
            
            temp = temp.next;

        }
        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }

    public static void main(String[] args) {
        
    }
}