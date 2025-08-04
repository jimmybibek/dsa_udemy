public class Main {
    public static void main(String[] args) {
        Node ten = new Node(10);
        Node twenty = new Node(20);
        Node therty = new Node(30);
        Node forty = new Node(40);
        Node fifty = new Node(50);


        Node head = ten;
        ten.setNext(twenty);
        twenty.setNext(therty);
        therty.setNext(forty);
        forty.setNext(fifty);
//       no need to do fifty.setNext(null) as null already defined in the Node class

        System.out.println("Length: "+findLength(head));
        printLinkedList(head);

        head=insertAtFront(head,5);
        System.out.println("Length: "+findLength(head));
        printLinkedList(head);

        head = deleteFromFront(head);
        System.out.println("Length: "+findLength(head));
        printLinkedList(head);
    }

    public static int findLength(Node head) {
        int length = 0;
        Node curr=head;
        while (curr != null) {
            curr = curr.getNext();
            length++;
        }
        return length;
    }
    public static Node insertAtFront(Node head,int data){
        Node nn = new Node(data);
        if(head==null){
            head = nn;
        }else {
            nn.setNext(head);
            head = nn;
        }
        return head;
    }

    public static Node deleteFromFront(Node head){
        if(head!=null){
            head=head.getNext();
        }
        return head;
    }
    public static void printLinkedList(Node head){
        Node current = head;
        while (current!=null){
            System.out.print(current.getData()+" ");
            current = current.getNext();
        }
        System.out.println(" ");
    }
}
