import java.util.Iterator;
import java.util.LinkedList;

public class InbuildLinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);
        linkedList.add(40);
        linkedList.add(2,50);



        // normal itarate

        Iterator<Integer> iterate = linkedList.iterator();
        System.out.println("Normal list:");
        while (iterate.hasNext()){
            System.out.print(iterate.next()+" ");
        }
        System.out.println();

        // iterate over a linked list in reverse order

        Iterator<Integer> reviterate = linkedList.descendingIterator();
        System.out.println("Reversed list:");
        while (reviterate.hasNext()){
            System.out.print(reviterate.next()+" ");
        }
        System.out.println();

        // to see whether the element is present in the list or not

        System.out.println("Element is present? :"+linkedList.contains(30));
        System.out.println("Element is present? :"+linkedList.contains(70));
    }
}
