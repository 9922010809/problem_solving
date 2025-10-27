
import java.util.*;

public class LinkedlistDemo {
    public static void main(String[] args) {
        LinkedList linkedlist1 = new LinkedList();
        linkedlist1.add("item 2");
        linkedlist1.add("item 3");
        linkedlist1.add("item 4");
        linkedlist1.add("item 5");
        linkedlist1.addFirst("item 0");
        linkedlist1.addLast("item 6");
        linkedlist1.add(1, "item 1");
        System.out.println(linkedlist1);
        linkedlist1.remove("item 6");
        System.out.println(linkedlist1);
        System.out.println("\n updating linked list items");
        linkedlist1.set(0, "RED");
        linkedlist1.set(1, "BLUE");
        linkedlist1.set(2, "GREEN");
        linkedlist1.set(3, "YELLOW");
        linkedlist1.set(4, "PURPLE");
        System.out.println(linkedlist1);
    }
}
