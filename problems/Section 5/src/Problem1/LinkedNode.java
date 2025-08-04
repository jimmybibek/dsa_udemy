package Problem1;

public class LinkedNode {
    public static void main(String[] args) {

        // created first linkedlist
        Node one = new Node(4);
        Node two = new Node(30);
        Node three = new Node(40);
        Node four = new Node(50);
        Node five = new Node(60);

        Node headA =one;
        one.setNext(two);
        two.setNext(three);
        three.setNext(four);
        four.setNext(five);

        // created second linkedlist
        Node ten = new Node(15);
        Node twenty = new Node(30);
        Node therty = new Node(40);
        Node forty = new Node(41);
        Node fifty = new Node(50);
        Node sixty = new Node(60);

        Node headB = ten;
        ten.setNext(twenty);
        twenty.setNext(therty);
        therty.setNext(forty);
        forty.setNext(fifty);
        fifty.setNext(sixty);

        getIntersectionNode(headA,headB);

    }
    public static void getIntersectionNode(Node headA,Node headB) {
        int m = findLength(headA);
        int n = findLength(headB);
        Node fp = headA, sp = headB; //  fp =  first pointer & sp = second pointer
        int j=0;
        if (m < n) {
            for(int i = 0; i < n - m; i++) {
                sp = sp.getNext();
                j++;
            }
        } else if(m > n){
            for(int i = 0; i < m - n; i++) {
                fp = fp.getNext();
                j++;
            }
        }
        Node ans = findSameNode(fp,sp,j);
        if(ans!= null){
            System.out.println(ans.getData());
        }else {
            System.out.println("No intersection point: 0");
        }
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

    public static Node findSameNode(Node fp,Node sp,int j){
        while(fp!=null && sp != null){
            if(fp.getData() == sp.getData()){
                System.out.print("Intersection found at index: ["+j+"] for bigger Linkedlist and the element is: ");
                return fp;
            }else{
                fp=fp.getNext();
                sp=sp.getNext();
                j++;
            }
        }
        return null;
    }

}
