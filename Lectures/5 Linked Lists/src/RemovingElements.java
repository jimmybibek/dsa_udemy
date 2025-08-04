import java.util.Iterator;
import java.util.LinkedList;

public class RemovingElements {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);

        linkedList.add(40);
        linkedList.add(40);
        linkedList.add(60);
        linkedList.add(70);
        printlinkedlist(linkedList);


        linkedList.removeLastOccurrence(40);
        printlinkedlist(linkedList);


        linkedList.remove(1);
        printlinkedlist(linkedList);

    }

    public static void printlinkedlist(LinkedList<Integer> linkedList){
        Iterator<Integer> iterate = linkedList.iterator();
        while (iterate.hasNext()){
            System.out.print(iterate.next()+" ");
        }
        System.out.println();
    }
}
