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
        Node newNode = new Node(data);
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
        Node newNode = new Node(data);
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
        Node newNode = new Node(data);
        Node temp = head;
        for(int i=0;i<pos-1;i++){
            
            temp = temp.next;

        }
        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }

    public void Traversal(){
        if(head==null){
            System.out.println("The list is empty");
            return;
        }
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    // Searching based on position
    public int FindPos(int key){
        Node temp = head;
        int pos = 1;
        
        
        while(temp!=null){
            if(temp.data==key){
                System.out.println("Element "+key+" Found at position: "+pos);
                return pos;
            }
            else{
                temp = temp.next;
                pos++;
            }
        }
        return -1;
    }

    // Update using position
    public void UpdateatPosition(int pos, int element){
        Node temp = head;
        int count =1;

        if(temp==null){
            System.out.println("Linked List is empty");
            return;
        }
        if(pos<1){
            System.out.println("Invalid Position");
            return;
        }
        while(count<pos && temp!=null){
            
            
            temp = temp.next;
            count++;
        }
        if(temp==null){
            System.out.println("Position not found");
        }
        temp.data = element;
        System.out.println("Element added ");
    }

    // deletion of head
    public void Deletehead(){
        if(head==null){
            System.out.println("Linked list is empty");
        }
        head = head.next;
        System.out.println("Head Deleted..");
    }

    public void Deletetail(){
        if(head==null){
            System.out.println("Linked List is empty");
        }
        Node temp = head;
        if(head.next==null){
            
        }
    }

    public int getSize(){
        return size;
    }

    public int gethead(){
        if(head==null){
            return -1;
        }else{
            return head.data;
        }
        
    }



    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        // Insert at beginning
        list.insertatbeginning(10);
        list.insertatbeginning(20);

        // Insert at end
        list.insertatend(30);
        list.insertatend(40);

        System.out.println("Linked List:");
        list.Traversal();
        System.out.println("Before inserting 25 at position 2:");
         System.out.println("Size: " + list.getSize());

        // Insert at position
        list.insertatposition(25, 2);

        System.out.println("After inserting 25 at position 2:");
        list.Traversal();

        System.out.println("Size: " + list.getSize());

        list.FindPos(30);
        list.UpdateatPosition(3,70);

        list.Deletehead();
        list.Traversal();



    
    }
}